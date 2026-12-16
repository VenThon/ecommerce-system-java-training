package com.venthon.ecommerce.domain.usecase;

import com.venthon.ecommerce.domain.valueobject.BusinessId;
import com.venthon.ecommerce.domain.valueobject.Money;
import com.venthon.ecommerce.domain.valueobject.ProductId;
import com.venthon.ecommerce.domain.dto.CreateOrderCommand;
import com.venthon.ecommerce.domain.dto.CreateOrderResult;
import com.venthon.ecommerce.domain.entity.Business;
import com.venthon.ecommerce.domain.entity.Order;
import com.venthon.ecommerce.domain.entity.Product;
import com.venthon.ecommerce.domain.event.OrderCreatedEvent;
import com.venthon.ecommerce.domain.exception.OrderDomainException;
import com.venthon.ecommerce.domain.mapper.OrderDomainMapper;
import com.venthon.ecommerce.domain.port.output.repository.BusinessRepository;
import com.venthon.ecommerce.domain.port.output.repository.CustomerRepository;
import com.venthon.ecommerce.domain.port.output.repository.OrderRepository;
import com.venthon.ecommerce.domain.port.output.publisher.OrderCreatedMessagePublisher;
import com.venthon.ecommerce.domain.service.OrderDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j //For view logging message
@RequiredArgsConstructor
public class CreateOrderUseCase {

    private final OrderDomainService orderDomainService;
    private final OrderDomainMapper orderDomainMapper;

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final BusinessRepository businessRepository;

    private final OrderCreatedMessagePublisher orderCreatedMessagePublisher;

    //@Transactional
    public CreateOrderResult execute(CreateOrderCommand createOrderCommand) {
        log.info("executing CreateOrderUseCase: {}", createOrderCommand);

        // Validate customer
        customerRepository.findCustomer(createOrderCommand.customerId())
                .orElseThrow(() -> new OrderDomainException("Could not find customer with ID: " + createOrderCommand.customerId()));

        // Validate business
        List<Product> products = createOrderCommand.items().stream()
                .map(commandOrderItem -> Product.builder()
                        .id(new ProductId(commandOrderItem.productId()))
                        .price(new Money(commandOrderItem.price()))
                        .build())
                .toList();

        Business business = Business.builder()
                .id(new BusinessId(createOrderCommand.businessId()))
                .products(products)
                .build();

        business = businessRepository.findBusiness(business)
                .orElseThrow(() -> new OrderDomainException("Could not find business with ID: " + createOrderCommand.businessId()));

        log.info("Found business: {}", business);

        // Invoke order domain logic
        log.info("Invoke order domain logic: {}", createOrderCommand);
        Order order = orderDomainMapper.createOrderCommandToOrder(createOrderCommand);
        log.info("Order price: {}", order.getPrice().getAmount());
        log.info("Order street address: {}", order.getDeliveryAddress().street());
        OrderCreatedEvent orderCreatedEvent = orderDomainService.validateAndInitiateOrder(order, business);
        log.info("Order created event: {}", orderCreatedEvent.getOrder().getId());

        // Save order into database
        Order savedOrder = orderRepository.saveOrder(order);
        if (savedOrder == null) {
            throw  new OrderDomainException("Could not save order into database");
        }

        // Publish order created event
        orderCreatedMessagePublisher.publish(orderCreatedEvent);

        return new CreateOrderResult(savedOrder.getId().value());
    }
}

//Insert,Update, Delete => Command => Transaction
//Select => Query => Transaction Read Only
// Create Pattern => Command Query Responsibility Segregation

package com.venthon.ecommerce.order.messaging.mapper;


import com.venthon.ecommerce.domain.dto.CancelOrderPaymentCommand;
import com.venthon.ecommerce.domain.dto.CompleteOrderPaymentCommand;
import com.venthon.ecommerce.rocketmq.model.PaymentResponseModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMessagingMapper {

    CompleteOrderPaymentCommand paymentResponseModelToCompleteOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );

    CancelOrderPaymentCommand paymentResponseModelToCancelOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );
}

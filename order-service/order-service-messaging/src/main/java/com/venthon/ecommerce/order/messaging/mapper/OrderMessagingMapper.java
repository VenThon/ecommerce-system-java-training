package co.istad.chanchhaya.ecommerce.order.messaging.mapper;

import co.istad.chanchhaya.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import co.istad.chanchhaya.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import co.istad.chanchhaya.ecommerce.rocketmq.model.PaymentResponseModel;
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

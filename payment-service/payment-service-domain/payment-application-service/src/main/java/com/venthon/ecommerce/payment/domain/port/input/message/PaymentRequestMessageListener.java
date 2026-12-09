package com.venthon.ecommerce.payment.domain.port.input.message;

import com.venthon.ecommerce.payment.domain.dto.CreatePaymentCommand;

public interface PaymentRequestMessageListener {

    void completePayment(CreatePaymentCommand createPaymentCommand);

    void cancelPayment(CreatePaymentCommand cancelPaymentCommand);

}

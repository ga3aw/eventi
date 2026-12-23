
package tn.pi.eventisoap.soap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import tn.pi.eventisoap.soap.contract.*;
import tn.pi.eventisoap.soap.dto.PaymentInitiationDTO;
import tn.pi.eventisoap.soap.dto.PaymentStatusDTO;
import tn.pi.eventisoap.soap.service.PaymentService;

@Endpoint
public class PaymentEndpoint {

    private static final String NAMESPACE_URI =
            "http://eventi.tn/soap/payment";

    private final PaymentService paymentService;

    public PaymentEndpoint(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "processPaymentRequest"
    )
    @ResponsePayload
    public ProcessPaymentResponse processPayment(
            @RequestPayload ProcessPaymentRequest request) {

        PaymentInitiationDTO result =
                paymentService.processPayment(request.getBookingId());

        ProcessPaymentResponse response = new ProcessPaymentResponse();

        response.setBookingId(result.bookingId());
        response.setPaymentReference(result.paymentReference());
        response.setStatus(result.status());
        response.setMessage(result.message());

        return response;
    }

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "getPaymentStatusRequest"
    )
    @ResponsePayload
    public GetPaymentStatusResponse getPaymentStatus(
            @RequestPayload GetPaymentStatusRequest request) {

        PaymentStatusDTO result =
                paymentService.getPaymentStatus(request.getBookingId());

        GetPaymentStatusResponse response = new GetPaymentStatusResponse();

        response.setBookingId(result.bookingId());
        response.setPaymentReference(result.paymentReference());
        response.setStatus(result.status());
        response.setAmount(result.amount());
        response.setCurrency(result.currency());
        response.setMessage(result.message());

        return response;
    }
}

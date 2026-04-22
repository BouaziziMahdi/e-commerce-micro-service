package com.mahdibou.payment.payment;


import com.mahdibou.payment.notification.NotificationProducer;
import com.mahdibou.payment.notification.PaymentNotificationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository repository;
    private final PaymentMapper mapper;
    private final NotificationProducer notificationProducer;

    public Integer createPayment(PaymentRequest request) {
        log.info("testssssssss",request);
        var payment = this.repository.save(this.mapper.toPayment(request));
        log.info("Payment processed successfully");
        try {
            this.notificationProducer.sendNotification(
                    new PaymentNotificationRequest(
                            request.orderReference(),
                            request.amount(),
                            request.paymentMethod(),
                            request.customer().firstname(),
                            request.customer().lastname(),
                            request.customer().email()
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send payment notification", e);
        }

        return payment.getId();
    }
}
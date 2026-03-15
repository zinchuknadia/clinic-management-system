package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.PaymentNotFoundException;
import com.lpnu.MedicalClinic.model.Payment;
import com.lpnu.MedicalClinic.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.getAllPayments();
    }

    public Payment getPaymentById(int id) {
        return paymentRepository.getPaymentById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment with id " + id + " does not exist"));
    }

    public Payment createPayment(Payment payment) {
        return paymentRepository.addPayment(payment);
    }

    public Payment updatePayment(int id, Payment payment) {
        Payment updatedPayment = getPaymentById(id);
        return paymentRepository.updatePayment(id, payment);
    }

    public void deletePayment(int id) {
        Payment deletedPayment = getPaymentById(id);
        paymentRepository.deletePayment(id);
    }
}

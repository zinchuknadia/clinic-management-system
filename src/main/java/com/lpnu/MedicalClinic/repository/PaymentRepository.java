package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Payment;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Repository
public class PaymentRepository {
    private Map<Integer, Payment> payments = new HashMap<>();
    private int idCounter;

    public PaymentRepository() {
        this.payments.put(1, new Payment(BigDecimal.valueOf(650), "cash", "payed", LocalDateTime.of(2024, 8, 21, 9, 0), 3, 1));
        this.payments.put(2, new Payment(BigDecimal.valueOf(350), "card", "payed", LocalDateTime.of(2025, 5, 10, 14, 0), 2, 3));
        this.payments.put(3, new Payment(BigDecimal.valueOf(500), "cash", "not payed", LocalDateTime.of(2026, 4, 1, 18, 0), 2, 2));
        idCounter = 3;
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments.values());
    }

    public Optional<Payment> getPaymentById(int id) {
        return Optional.ofNullable(payments.get(id));
    }

    public Payment addPayment(Payment payment) {
        this.payments.put(++idCounter, payment);
        return payment;
    }

    public Payment updatePayment(int id, Payment payment) {
        this.payments.replace(id, payment);
        return payments.get(id);
    }

    public void deletePayment(int id) {
        this.payments.remove(id);
    }
}

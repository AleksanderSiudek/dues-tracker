package com.duetracker.payment;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class PaymentRepository {
    private final PaymentRepositoryJpa jpa;

    public PaymentRepository(PaymentRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    public void deleteAll() {
        jpa.deleteAll();
    }

    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    public Payment save(Payment payment) {
        var saved = jpa.save(PaymentMapper.toEntity(payment));
        return PaymentMapper.toDomain(saved);
    }

    public List<Payment> findByMember(Long memberId) {
        return jpa.findByIdOfMember(memberId).stream().map(PaymentMapper::toDomain).toList();
        // return findAll().stream().filter(payment ->
        // payment.idOfMember().equals(memberId)).toList();
    }

    public List<Payment> findAll() {
        return jpa.findAll().stream().map(PaymentMapper::toDomain).toList();
    }
}

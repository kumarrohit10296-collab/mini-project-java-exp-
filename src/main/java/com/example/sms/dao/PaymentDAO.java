package com.example.sms.dao;

import com.example.sms.model.Payment;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentDAO {
    private final SessionFactory sessionFactory;

    public PaymentDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Long save(Payment p) {
        return (Long) sessionFactory.getCurrentSession().save(p);
    }
}

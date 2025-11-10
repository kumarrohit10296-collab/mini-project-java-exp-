package com.example.sms.service;

import com.example.sms.dao.PaymentDAO;
import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Payment;
import com.example.sms.model.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeService {

    private final StudentDAO studentDAO;
    private final PaymentDAO paymentDAO;

    public FeeService(StudentDAO studentDAO, PaymentDAO paymentDAO) {
        this.studentDAO = studentDAO;
        this.paymentDAO = paymentDAO;
    }

    @Transactional
    public void payFee(Long studentId, double amount) {
        Student s = studentDAO.findById(studentId);
        if (s == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        // deduct amount from balance
        s.setBalance(s.getBalance() - amount);
        studentDAO.update(s);
        // record payment
        Payment p = new Payment(amount, s);
        paymentDAO.save(p);
        // You could simulate an error here to see rollback: e.g., throw new RuntimeException("fail");
    }

    @Transactional
    public void refundFee(Long studentId, double amount) {
        Student s = studentDAO.findById(studentId);
        if (s == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        s.setBalance(s.getBalance() + amount);
        studentDAO.update(s);
        Payment p = new Payment(-amount, s);
        paymentDAO.save(p);
    }
}

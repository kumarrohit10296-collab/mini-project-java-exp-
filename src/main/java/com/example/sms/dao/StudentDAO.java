package com.example.sms.dao;

import com.example.sms.model.Student;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;
import java.util.List;

@Repository
public class StudentDAO {

    private final SessionFactory sessionFactory;

    public StudentDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Long save(Student s) {
        return (Long) sessionFactory.getCurrentSession().save(s);
    }

    public void update(Student s) {
        sessionFactory.getCurrentSession().update(s);
    }

    public void delete(Student s) {
        sessionFactory.getCurrentSession().delete(s);
    }

    public Student findById(Long id) {
        return sessionFactory.getCurrentSession().get(Student.class, id);
    }

    @SuppressWarnings("unchecked")
    public List<Student> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Student").list();
    }
}

package com.example.sms.dao;

import com.example.sms.model.Course;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseDAO {

    private final SessionFactory sessionFactory;

    public CourseDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Long save(Course c) {
        return (Long) sessionFactory.getCurrentSession().save(c);
    }

    public Course findById(Long id) {
        return sessionFactory.getCurrentSession().get(Course.class, id);
    }

    @SuppressWarnings("unchecked")
    public List<Course> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Course").list();
    }
}

package com.example.sms.config;

import com.example.sms.dao.CourseDAO;
import com.example.sms.dao.PaymentDAO;
import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Course;
import com.example.sms.model.Payment;
import com.example.sms.model.Student;
import com.example.sms.service.FeeService;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = "com.example.sms")
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        // these properties are also set via hibernate.properties; keep defaults for H2
        ds.setDriverClassName("org.h2.Driver");
        ds.setUrl("jdbc:h2:mem:smsdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE");
        ds.setUsername("sa");
        ds.setPassword("");
        return ds;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory() throws IOException {
        LocalSessionFactoryBean lsfb = new LocalSessionFactoryBean();
        lsfb.setDataSource(dataSource());
        lsfb.setAnnotatedClasses(Student.class, Course.class, Payment.class);
        Properties props = new Properties();
        props.load(new ClassPathResource("hibernate.properties").getInputStream());
        lsfb.setHibernateProperties(props);
        return lsfb;
    }

    @Bean
    public SessionFactory sessionFactoryBean() throws IOException {
        return sessionFactory().getObject();
    }

    @Bean
    public HibernateTransactionManager transactionManager() throws IOException {
        HibernateTransactionManager tx = new HibernateTransactionManager();
        tx.setSessionFactory(sessionFactoryBean());
        return tx;
    }

    // DAOs and services (constructed manually to show DI; component-scan picks up @Repository/@Service too)
    @Bean
    public StudentDAO studentDAO() throws IOException {
        return new StudentDAO(sessionFactoryBean());
    }

    @Bean
    public CourseDAO courseDAO() throws IOException {
        return new CourseDAO(sessionFactoryBean());
    }

    @Bean
    public PaymentDAO paymentDAO() throws IOException {
        return new PaymentDAO(sessionFactoryBean());
    }

    @Bean
    public FeeService feeService() throws IOException {
        return new FeeService(studentDAO(), paymentDAO());
    }
}

package com.example.sms;

import com.example.sms.config.AppConfig;
import com.example.sms.dao.CourseDAO;
import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Course;
import com.example.sms.model.Student;
import com.example.sms.service.FeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.support.OpenSessionInViewFilter;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws Exception {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        StudentDAO studentDAO = ctx.getBean(StudentDAO.class);
        CourseDAO courseDAO = ctx.getBean(CourseDAO.class);
        FeeService feeService = ctx.getBean(FeeService.class);

        // Create sample courses
        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().beginTransaction();
        Course c1 = new Course("Computer Science", "3 years");
        Course c2 = new Course("Mathematics", "2 years");
        courseDAO.save(c1);
        courseDAO.save(c2);
        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();

        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n--- Online Student Management ---");
            System.out.println("1. Add student");
            System.out.println("2. Assign course to student");
            System.out.println("3. Update student");
            System.out.println("4. Delete student");
            System.out.println("5. View all students");
            System.out.println("6. Pay fee");
            System.out.println("7. Refund fee");
            System.out.println("8. Exit");
            System.out.print("Choose: ");
            int choice = Integer.parseInt(sc.nextLine());
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Initial balance: ");
                        double bal = Double.parseDouble(sc.nextLine());
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().beginTransaction();
                        Student s = new Student(name, null, bal);
                        studentDAO.save(s);
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                        System.out.println("Student added: " + s);
                        break;
                    case 2:
                        System.out.print("Student ID: ");
                        Long sid = Long.parseLong(sc.nextLine());
                        System.out.print("Course ID: ");
                        Long cid = Long.parseLong(sc.nextLine());
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().beginTransaction();
                        Student st = studentDAO.findById(sid);
                        Course cr = courseDAO.findById(cid);
                        if (st == null || cr == null) {
                            System.out.println("Student or Course not found.");
                            ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                            break;
                        }
                        st.setCourse(cr);
                        studentDAO.update(st);
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                        System.out.println("Course assigned.");
                        break;
                    case 3:
                        System.out.print("Student ID: ");
                        Long uid = Long.parseLong(sc.nextLine());
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().beginTransaction();
                        Student upd = studentDAO.findById(uid);
                        if (upd == null) {
                            System.out.println("Not found");
                            ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                            break;
                        }
                        System.out.print("New name (leave blank to skip): ");
                        String nn = sc.nextLine();
                        if (!nn.isBlank()) upd.setName(nn);
                        System.out.print("New balance (leave blank to skip): ");
                        String nb = sc.nextLine();
                        if (!nb.isBlank()) upd.setBalance(Double.parseDouble(nb));
                        studentDAO.update(upd);
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                        System.out.println("Updated: " + upd);
                        break;
                    case 4:
                        System.out.print("Student ID: ");
                        Long delId = Long.parseLong(sc.nextLine());
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().beginTransaction();
                        Student dstudent = studentDAO.findById(delId);
                        if (dstudent != null) studentDAO.delete(dstudent);
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                        System.out.println("Deleted if existed.");
                        break;
                    case 5:
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().beginTransaction();
                        List<Student> all = studentDAO.findAll();
                        ctx.getBean(org.hibernate.SessionFactory.class).getCurrentSession().getTransaction().commit();
                        all.forEach(System.out::println);
                        break;
                    case 6:
                        System.out.print("Student ID: ");
                        Long psid = Long.parseLong(sc.nextLine());
                        System.out.print("Amount: ");
                        double amt = Double.parseDouble(sc.nextLine());
                        // FeeService methods are @Transactional; they will manage transactions
                        feeService.payFee(psid, amt);
                        System.out.println("Payment processed.");
                        break;
                    case 7:
                        System.out.print("Student ID: ");
                        Long rsid = Long.parseLong(sc.nextLine());
                        System.out.print("Amount: ");
                        double ramt = Double.parseDouble(sc.nextLine());
                        feeService.refundFee(rsid, ramt);
                        System.out.println("Refund processed.");
                        break;
                    case 8:
                        running = false;
                        break;
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
                ex.printStackTrace(System.out);
            }
        }

        ctx.close();
        System.out.println("Goodbye.");
    }
}

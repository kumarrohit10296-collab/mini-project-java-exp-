# Online Student Management System (Spring + Hibernate)
Console-based mini project demonstrating:
- Spring Java-based configuration (DI)
- Hibernate ORM for CRUD
- Transaction management for payments/refunds (@Transactional)
- H2 in-memory database (default) — can be switched to MySQL in AppConfig

## How to run
1. Install JDK 11+ and Maven.
2. From project root run:
   `mvn compile exec:java -Dexec.mainClass="com.example.sms.MainApp"`
   (Or import into IntelliJ/Eclipse and run `MainApp`.)
3. Follow console menu.

## Switch to MySQL
Update JDBC properties in `src/main/resources/hibernate.properties` and add MySQL connector dependency.

## Files included
- `pom.xml`
- `src/main/java/com/example/sms` (entities, dao, service, config, MainApp)
- `src/main/resources/hibernate.properties`

This project is a minimal educational example to illustrate integration patterns.

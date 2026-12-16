# FoodProj
Smart Food Delivery Management System
A Java-based food delivery management application developed for the Software Engineering — Fall 2026 course. The project models restaurant menus, customer orders, driver assignment, payments, pricing, and order-status notifications. It includes an interactive console interface and automated tests.
Features
User authentication and role-based customer/manager workflows
Browse restaurants and menus, and place orders
Standard, Express, and Scheduled order types
Order tracking, status updates, and cancellation
Driver assignment and delivery eligibility for different vehicle types
Distance-based delivery fees and dynamic pricing strategies
Cash payment processing
Customer, restaurant, and driver notifications using the Observer pattern
In-memory repositories for application data
Technologies
Java 8, Maven, Eclipse IDE
JUnit 5 and Mockito for automated testing
JaCoCo for code coverage
GitHub Actions and SonarQube Cloud (SonarCloud) for code quality analysis
Design
The application uses object-oriented design principles and several patterns:
Strategy: delivery pricing, dynamic pricing, and driver selection
Observer: order-related notifications
Repository: separation of data access from business logic
Main source packages: `domain`, `service`, `Strategy`, `observer`, `presistance`, `time`, and `presentation`.
Getting Started
Prerequisites: JDK 8 or later and Maven.
Clone this repository and open it as an existing Maven project in Eclipse, or work from a terminal.
Compile the application:
```bash
   mvn clean compile
   ```
Run `SoftwareProj.SmartFoodSys.App` from Eclipse (Run As → Java Application) to launch the console menu.
Some email-notification features require local environment configuration. Keep credentials in a local `.env` file and never commit secrets to GitHub.
Testing
Run all unit and integration tests:
```bash
mvn test
```
Run tests and generate the JaCoCo report:
```bash
mvn clean verify
```
When enabled by the Maven configuration, the HTML coverage report is generated under `target/site/jacoco/index.html`.
Project Documentation
The Phase 2 submission includes a report covering SonarCloud analysis before and after refactoring, code smells and improvements, code coverage, and a UML class diagram generated from the Java source code.
Authors
Atheer Jarrar
Sara Saadeddin
Course: Software Engineering — Fall 2026

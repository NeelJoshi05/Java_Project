SIMPLE ORDERING SYSTEM - JDBC MINI PROJECT

REQUIREMENTS
- JDK 8 or later
- XAMPP with MySQL (or MariaDB) running
- MySQL Connector/J (the included mysql-connector-j-26.10.0.jar)

HOW TO RUN
1. Start MySQL in the XAMPP Control Panel.
2. Open phpMyAdmin, select the Import tab, and import ordering_system.sql.
3. Open a terminal inside the OrderingSystem folder.
4. Compile:
   javac -cp mysql-connector-j-26.10.0.jar -d out src/model/*.java src/exception/*.java src/db_config/*.java src/service/*.java src/main/*.java
5. Run:
   java -cp "out;mysql-connector-j-26.10.0.jar" main.OrderingSystem

DATA STORAGE
Users, products, stock quantities, and orders are read from and saved to the
ordering_system MySQL database. The connection defaults to XAMPP's usual
settings: localhost:3306, user root, and an empty password. To use different
credentials, set ORDERING_DB_URL, ORDERING_DB_USER, and ORDERING_DB_PASSWORD
environment variables before starting the program.

Existing data/*.txt files are not used or imported automatically.

PROJECT FLOW
- Register as Seller or Consumer.
- Seller logs in and adds products.
- Consumer logs in, views available products and places orders.
- Product stock decreases when an order is placed.
- Seller sees orders received for their products.
- Consumer sees only their own order history.

CORE JAVA CONCEPTS
- Encapsulation: private fields and getters in model classes.
- Inheritance: Seller and Consumer extend User.
- Abstraction: User is an abstract class with getRole().
- Method overloading: OrderingService.addProduct() has two forms.
- Exception handling: custom OrderingException and input validation.
- Packages: main, model, service, exception.
- JDBC: DatabaseStore reads and writes MySQL records using prepared statements.
- Transactions: stock reduction and order insertion happen together.

IMPORTANT
This is a simple educational demonstration. Passwords are stored as plain text.
It is not intended for production use.

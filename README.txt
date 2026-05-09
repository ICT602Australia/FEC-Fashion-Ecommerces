==========================================
   FEC - Fashion E-Commerce Platform
   README - How to Run
==========================================

PROJECT OVERVIEW:
-----------------
FEC (Fashion E-Commerce Centre) is a command-line
Java application simulating a fashion e-commerce
platform with Customer, Seller and Admin roles.

SYSTEM REQUIREMENTS:
--------------------
- Java JDK 17 or higher
- IntelliJ IDEA (recommended)

HOW TO RUN IN INTELLIJ:
------------------------
1. Open IntelliJ IDEA
2. Click File → Open
3. Select the FEC-Fashion-Ecommerce project folder
4. Wait for project to load
5. Navigate to src/Main.java
6. Right-click Main.java → Click "Run 'Main'"

HOW TO RUN VIA COMMAND LINE:
-----------------------------
1. Open terminal/command prompt
2. Navigate to project folder:
   cd path/to/FEC-Fashion-Ecommerce
3. Compile:
   javac -d out src/model/*.java src/repository/*.java src/service/*.java src/Main.java
4. Run:
   java -cp out Main

TEST CREDENTIALS:
-----------------
Customer  : alice@gmail.com   / alice123
Seller    : john@fec.com      / seller123
Admin     : admin@fec.com     / admin123

FEATURES DEMONSTRATED:
-----------------------
- User Registration & Login        (FR1, FR2)
- Product Browsing & Search        (FR3, FR4)
- Shopping Cart Management         (FR5)
- Order Placement                  (FR6)
- Payment Processing               (FR7)
- Order Tracking                   (FR8)
- Product Management (Seller)      (FR9)
- Inventory Management             (FR10)
- User Management (Admin)          (FR11)
- Sales Report Generation          (FR12)

ARCHITECTURE:
-------------
Layered (3-Tier) Architecture:
- Presentation Layer : Main.java (CLI)
- Service Layer      : service/
- Data Layer         : model/ + repository/

GROUP MEMBERS:
--------------
1. MD Raihan Uddin
2. MD Rabiul Hasan Riaz
3. Minhajur Rahaman
4. Muhammad Abu Musa Farhad
==========================================
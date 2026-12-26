# DCIT 201 - Programming I Assignment 1

**Name:** Rosemary Adjei

**Student ID:** 22491154

**GitHub Repository:** https://github.com/Rosie-hub1/dcit201-assignment1-java-22491154

## Project Overview

This repository contains my DCIT 201 Programming I Assignment 1. The assignment demonstrates four important Object-Oriented Programming (OOP) concepts in Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is stored in its own folder and contains the Java classes and test program required for that question.

## Project Structure

This repository is organised into four folders, with each folder containing the Java files for its respective question. The `.gitignore` file prevents compiled Java `.class` files from being tracked by Git.

```text
dcit201-assignment1-java-22491154/
│
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
├── q4-abstraction/
├── .gitignore
└── README.md
```

## How to Run Each Question

Each question can be compiled and run independently.

**Question 1 – Encapsulation**
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

**Question 2 – Inheritance**
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

**Question 3 – Polymorphism**
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Question 4 – Abstraction**
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Question 1 Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Negative withdrawal: false
Transfer to same wallet: false
Transfer to null wallet: false
Invalid new PIN: false
Daily limit exceeded: false
PIN changed: true
Wrong old PIN: false
Invalid phone caught: Invalid phone number
Invalid PIN caught: Invalid PIN

Final Wallet Details:
Ama Mensah (024****567): GHS 6200.00
Kojo Mensah (055****543): GHS 300.00
```

### Question 2 Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
Fare for 20 km: GHS 21.0
--------------------------------
Reg: GW-2345-25 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.0
--------------------------------
Reg: GT-3456-26 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.0
--------------------------------
Reg: GV-4567-26 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 90.0
--------------------------------
```

### Question 3 Output

```text
Staff ID: ST001 | Name: Ama | Role: Salaried | Pay: GHS 2500.0
Staff ID: ST002 | Name: Kojo | Role: Hourly | Pay: GHS 3500.0
Staff ID: ST003 | Name: Akosua | Role: Commission | Pay: GHS 2500.0
Staff ID: ST004 | Name: Yaw | Role: Intern | Pay: GHS 1200.0

Total Payroll: GHS 9700.0
10% Bonus for Ama: GHS 250.0
15% Bonus for Ama: GHS 375.0
Ama is a salaried employee.
Kojo worked 170.0 hours.
Akosua made sales of GHS 10000.0
Yaw receives a fixed stipend of GHS 1200.0
```

### Question 4 Output

```text
Channel: SMS | Recipient: 0241234567 | Message: Your order has been confirmed. | Cost: GHS 0.05
Channel: Email | Recipient: ama@gmail.com | Message: Welcome to our notification se... | Cost: GHS 0.0
Channel: Push Notification | Recipient: tok_123456789 | Message: You have a new update. | Cost: GHS 0.0
Failed: Invalid recipient - 12345
Channel: SMS | Recipient: 0551234567 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.1
Total Notification Cost: GHS 0.15
SMS scheduled for 2026-12-27 10:00
Email scheduled for 2026-12-27 10:00
SMS scheduled for 2026-12-27 10:00
```

## Question 1 – Encapsulation

**1. Why is there no setBalance() method?**

There is no setBalance() method because the balance should only change through valid transactions such as deposits and withdrawals. This prevents users from changing the balance directly and bypassing the wallet's rules.

**2. Why is there no getPin() method?**

There is no getPin() method because the PIN is private and confidential. Allowing other classes to access it could expose the user's security information.

**3. What could go wrong if balance were public?**

If balance were public, other classes could change it directly without following the wallet's rules. For example, someone could increase the balance without making a deposit or set it to a negative amount.

## Question 2 – Inheritance

**Class Hierarchy**

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Attempt to Override getRegistrationNumber()**

I tried to override the `getRegistrationNumber()` method in the `Taxi` class.

The compiler produced this error:

```text
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:**

The error occurred because the `getRegistrationNumber()` method in the parent `Vehicle` class was declared as `final`. In Java, a final method cannot be overridden by a child class. Therefore, when I tried to override it in the `Taxi` class, the compiler reported an error. This shows that the `final` keyword prevents child classes from changing that method.

## Question 3 – Polymorphism

**1. Compile-time Polymorphism**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an `Employee` object, while the other accepts an `Employee` object and a bonus rate.

**2. Run-time Polymorphism**

Run-time polymorphism is demonstrated through method overriding. The child classes override methods such as `calculatePay()` and `getRole()` from the parent `Employee` class.

**3. Why does each employee display the correct role in an Employee[] array?**

The array is declared as `Employee[]`, but it stores objects from different child classes. Java checks the actual object type when an overridden method is called. This allows each employee to display the correct role and pay information.

## Question 4 – Abstraction

**Attempt to Create a Notification Object**

I tried to create a `Notification` object directly inside the `main` method.

The compiler produced this error:

```text
NotificationTest.java:18: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Test message");
                            ^
1 error
```

**Explanation:**

The error occurred because `Notification` is an abstract class. An abstract class cannot be instantiated directly. It is designed to be inherited by child classes such as `SmsNotification`, `EmailNotification`, and `PushNotification`.

`Notification` is an abstract class because it contains common properties and methods shared by all notification types, as well as abstract methods that the child classes must implement.

`Schedulable` is an interface because it defines a behavior that classes can implement. In this assignment, `SmsNotification` and `EmailNotification` implement it because they can be scheduled, while `PushNotification` does not.

## AI Usage Statement

I used ChatGPT as an AI tool during this assignment. I wrote the Java code myself, while ChatGPT reviewed my code, helped me identify and correct mistakes where necessary, and explained errors I encountered. It also helped me organize my README file by suggesting a good structure and guiding me on the appropriate words and English to use when explaining my work.


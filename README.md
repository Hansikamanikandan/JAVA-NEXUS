 <div align="center">

# ◈ JAVA NEXUS

### `FROM OBJECT-ORIENTED CONCEPTS TO REAL-WORLD SYSTEMS`

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=20&duration=2300&pause=700&color=F0A45D&center=true&vCenter=true&width=850&lines=Initializing+Java+Nexus...;Exploring+Inheritance+and+Polymorphism.;Designing+real-world+software+systems.;Building+with+Java%2C+one+concept+at+a+time." alt="Java Nexus animated introduction" />

<img src="https://capsule-render.vercel.app/api?type=rect&color=0:17100B,50:78451F,100:17100B&height=5&section=header" width="100%" />

**A SOFTWARE ENGINEERING PLAYGROUND BUILT WITH JAVA**

[![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
![OOP](https://img.shields.io/badge/Paradigm-OOP-C77D3D?style=for-the-badge)
![Learning](https://img.shields.io/badge/Focus-Practical%20Implementation-9B6A40?style=for-the-badge)

</div>

---

## `01 // THE VISION`

Programming concepts become meaningful when they solve practical problems.

**JAVA NEXUS** explores how Java Object-Oriented Programming concepts can be used to design and implement small real-world application models.

From managing employees and calculating food orders to handling bank transactions and hospital patient records, each program demonstrates a different programming concept through implementation.

**The objective:** Understand the architecture behind a program, not just its syntax.

## `02 // THE OOP ARCHITECTURE`

<div align="center">

```text
                 JAVA NEXUS
                      |
          ┌───────────┴───────────┐
          |                       |
      OOP CONCEPTS           APPLICATIONS
          |                       |
     ┌────┼────┐             ┌────┼────┐
     |    |    |             |    |    |
 Inheritance | Abstraction  Employee Banking
          Polymorphism      Hospital Food Order
          |                 Industry Expenses
      Packages
          |
   Exception Handling
```

</div>

## `03 // CLASS DIAGRAMS`

### A. Employee Inheritance

An Employee acts as the parent class. Manager inherits its properties and overrides salary calculation.

```mermaid
classDiagram
    class Employee {
        #int employeeId
        #String employeeName
        #double basicSalary
        +calculateSalary()
        +displayDetails()
    }

    class Manager {
        -double allowance
        +calculateSalary()
        +displayDetails()
    }

    Employee <|-- Manager
```

### B. Hospital Patient Management

An abstract Patient class provides a common structure for inpatient and outpatient records.

```mermaid
classDiagram
    class Patient {
        <<abstract>>
        #int patientId
        #String patientName
        #int age
        +calculateBill()* 
        +displayDetails()
    }

    class InPatient {
        -int daysAdmitted
        -double roomChargePerDay
        -double treatmentCharge
        +calculateBill()
    }

    class OutPatient {
        -double consultationFee
        -double medicineCharge
        +calculateBill()
    }

    Patient <|-- InPatient
    Patient <|-- OutPatient
```

### C. Food Order Polymorphism

The same method name accepts different parameter lists to calculate different order amounts.

```mermaid
classDiagram
    class FoodOrder {
        +calculateAmount(price)
        +calculateAmount(price, quantity)
        +calculateAmount(price, quantity, deliveryCharge)
        +calculateAmount(price, quantity, deliveryCharge, discount)
    }
```

## `04 // ARCHITECTURE FLOW`

<div align="center">

### EMPLOYEE MANAGEMENT FLOW

```text
        EMPLOYEE DETAILS
                |
                v
        CREATE EMPLOYEE
                |
                v
         CREATE MANAGER
                |
                v
       OVERRIDE SALARY METHOD
                |
                v
        CALCULATE SALARY
                |
                v
         DISPLAY RECORDS
```

### FOOD ORDER FLOW

```text
          ORDER DETAILS
                |
                v
       SELECT CALCULATION
                |
       ┌────────┼─────────┐
       |        |         |
     PRICE   QUANTITY  DELIVERY
       |        |         |
       └────────┼─────────┘
                |
                v
        APPLY DISCOUNT
                |
                v
         FINAL AMOUNT
```

### BANK EXCEPTION FLOW

```text
       ENTER WITHDRAWAL
                |
                v
       CHECK ACCOUNT BALANCE
                |
          ┌─────┴─────┐
          |           |
       SUFFICIENT   INSUFFICIENT
          |           |
          v           v
       WITHDRAW    THROW CUSTOM
          |        EXCEPTION
          v           |
       SUCCESS        v
          |       CATCH EXCEPTION
          |           |
          └─────┬─────┘
                v
        DISPLAY BALANCE
```

</div>

## `05 // PRACTICAL IMPLEMENTATION LAB`

| No. | Application | Java Concept | Practical Purpose |
|:---:|---|---|---|
| 01 | Employee Management | Inheritance | Employee and manager salary records |
| 02 | Food Order Management | Polymorphism | Different order amount calculations |
| 03 | Industry Expense Tracker | Packages | Organizing expense and balance calculations |
| 04 | Bank Account Management | Exception Handling | Handling insufficient balance during withdrawal |
| 05 | Hospital Patient Management | Abstraction & Inheritance | Different billing structures for patients |

## `06 // MODULE DEEP DIVE`

### 01. Employee Management System

- Employee ID and employee name
- Basic salary and manager allowance
- Gross salary and salary calculation
- Method overriding through inheritance

### 02. Food Order Management System

Four overloaded calculation methods:

1. Calculate using price only.
2. Calculate using price and quantity.
3. Calculate using price, quantity and delivery charge.
4. Calculate using price, quantity, delivery charge and discount.

### 03. Industry Expense Management

A Java package named `availableamount` contains separate classes for expense records and available funds.

The main program imports the package and calculates:

- Available amount
- Individual expenses
- Total expenses
- Remaining balance

### 04. Bank Account Exception Handling

- Opening bank balance
- Withdrawal request
- Balance validation
- Custom `InsufficientBalanceException`
- Try, catch and finally blocks

### 05. Hospital Patient Management

- Abstract Patient superclass
- InPatient subclass
- OutPatient subclass
- Different billing calculations
- Method overriding

## `07 // PROJECT STRUCTURE`

```text
JAVA-NEXUS/
│
├── 01_Inheritance_Employee/
│   └── EmployeeInheritance.java
│
├── 02_Polymorphism_Food_Order/
│   └── FoodOrderManagement.java
│
├── 03_Packages_Industry_Expenses/
│   ├── IndustryExpenseMain.java
│   └── availableamount/
│       ├── ExpenseOne.java
│       ├── ExpenseTwo.java
│       └── AvailableAmount.java
│
├── 04_Exception_Handling/
│   └── BankInsufficientBalance.java
│
├── 05_Abstraction_Hospital_Patient/
│   └── HospitalPatientManagement.java
│
└── README.md
```

## `08 // TECHNOLOGY STACK`

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Object_Oriented_Programming-78451F?style=for-the-badge)
![Packages](https://img.shields.io/badge/Java_Packages-9B6A40?style=for-the-badge)
![Exceptions](https://img.shields.io/badge/Exception_Handling-54351F?style=for-the-badge)

</div>

## `09 // LEARNING OUTCOMES`

Through these implementations, this repository explores:

- Building reusable classes and subclasses
- Understanding inheritance and method overriding
- Applying compile-time polymorphism through method overloading
- Designing abstract classes and implementing subclasses
- Organizing Java code using packages
- Handling exceptional situations with custom exceptions
- Translating real-world requirements into Java program structures

## `10 // THE ENGINEERING PRINCIPLE`

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=18&duration=2500&pause=800&color=F0A45D&center=true&vCenter=true&width=700&lines=Understand+the+concept.;Design+the+architecture.;Implement+the+logic.;Build+something+meaningful." alt="Engineering principle animation" />

### `GOOD CODE STARTS WITH GOOD STRUCTURE.`

</div>

---

## `11 // AUTHOR`

<div align="center">

### HANSIKA B. M

**Computer Science and Engineering Student**

Interested in software development, problem-solving and building practical applications through programming.

[![GitHub](https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge&logo=github)](https://github.com/Hansikamanikandan)

</div>

---

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=rect&color=0:17100B,50:78451F,100:17100B&height=5&section=footer" width="100%" />

### `JAVA NEXUS`

**CONCEPTS INTO CODE. CODE INTO APPLICATIONS.**

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=500&size=15&duration=2600&pause=800&color=F0A45D&center=true&vCenter=true&width=600&lines=Keep+learning.;Keep+building.;Keep+engineering." alt="Closing animation" />

*Built with Java | Learning through practical implementation*

</div>

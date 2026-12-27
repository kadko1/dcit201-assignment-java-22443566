# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** Kwaku Opoku Adomako  
**Student ID:** 22443566  
**Repository:** https://github.com/YOUR_USERNAME/dcit201-assignment1-java-22443566

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw 100 with wrong PIN: false
Withdraw 800 with correct PIN: true
Transfer 1000 from Ama to Kofi: true
Transfer to the same wallet: false
Transfer to null: false
Kofi withdraws 5000 (more than balance): false
Ama withdraws 3500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12 (too short): false
Change PIN correctly: true
Withdraw 50 with old PIN: false
Withdraw 50 with new PIN: true
Invalid phone number caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 6150.00
Kofi Boateng (020****543): GHS 1000.00
Ama's transactions: 4
Kofi's transactions: 1
```

### Answers

**Why is there no `setBalance()` and no `getPin()`?**
A `setBalance()` would let any code set the balance to any value, skipping the rules in `deposit()` and `withdraw()`. A `getPin()` would let any code read the PIN and then use it to withdraw money. The class only needs to check a PIN, never to give it out.

**What could go wrong if `balance` were public?**
Code outside the class could write `wallet.balance = 1000000;` or make it negative. No PIN would be checked, the daily limit would not apply and the transaction count would not change.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Answers

**Class hierarchy**

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Overriding `getRegistrationNumber()` in `Taxi`**

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

Compiler error:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass can override it. This stops a subclass from changing how a vehicle reports its registration number. I removed the method afterwards.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
E001 | Abena Asante | Salaried | GHS 4500.00
E002 | Yaw Darko | Hourly | GHS 4450.00
E003 | Efua Quaye | Commission | GHS 3500.00
E004 | Nii Lamptey | Intern | GHS 1200.00
Total payroll: GHS 13650.00
Default bonus for Abena Asante: GHS 450.00
15% bonus for Abena Asante: GHS 675.00
Abena Asante is on a fixed amount
Yaw Darko worked 172.0 hours
Efua Quaye sold GHS 30000.00
Nii Lamptey is on a fixed amount
```

### Answers

**Compile-time polymorphism** is the overloading of `calculateBonus` in `Payroll`. The two methods share a name but have different parameter lists, and the compiler picks one from the arguments.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()` in the subclasses. When `toString()` or `totalPayroll()` calls them, Java picks the version to run while the program is running.

**Why does each employee print the correct role in an `Employee[]`?**
The array type only decides which methods I am allowed to call. Each element still refers to its real object, such as an `Intern`. Java looks at that object's class when an overridden method is called (dynamic method dispatch), so `getRole()` returns that class's value.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Class is cancelled today. (GHS 0.05)
SMS to 0209876543: Reminder: DCIT 201 lab is on F... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are ready. (GHS 0.00)
Push to tok_abc123456: New notice posted. (GHS 0.00)
FAILED: invalid SMS recipient 12345
FAILED: invalid Email recipient kofi.example@com
FAILED: invalid Push recipient tok_123
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### Answers

**Trying `new Notification(...)`**

I added this line to `main`:

```java
Notification n = new Notification("0241234567", "Hi");
```

Compiler error:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: `getChannel()`, `isValidRecipient()` and `getCost()` have no body, so Java does not allow an object of the class itself. I removed the line afterwards.

**Why is `Notification` an abstract class but `Schedulable` an interface?**
All notifications are the same kind of thing and share fields, a constructor, getters and the `send()` method. An abstract class can hold that shared code. `Schedulable` is only an ability that some notifications have. SMS and email can be scheduled but push cannot, and a class can extend only one class while still implementing interfaces.

## AI use statement

I used Claude, an AI tool made by Anthropic. It explained the Java assignment, programs, the `.gitignore` and a draft of this README, including the written answers, from the assignment sheet. So i wrote the code and stumbled on some error so CLaude helped me identify the errors and work on them
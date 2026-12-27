# DCIT 201 - Assignment 1

**Name:** Josiah Nana Kwaku Nhyira Antwi  
**Student ID:** 22444852  
**Repository:** [https://github.com/theenlightened-1/dcit201-assignment1-java-22444852] 

---

## Question 1: Encapsulation

### How to Run
```console
javac *.java
java WalletTest
```

### Output
```console
--- DEPOSITS ---
Valid Deposit (GHS 6000) 
Invalid amount to be deposited.
Invalid Deposit (GHS -50) 

--- WITHDRAWALS ---
Invalid pin number
Wrong PIN withdrawal
Successful withdrawal (GHS 500)
Amount exceeds daily limit
Exceeds daily limit (GHS 4800)
Invalid amount to withdraw
Larger than balance (GHS 10000)

--- TRANSFER ---
Transfer GHS 1200 from Kwame to Joyce

--- CHANGE PIN ---
Changing Kwame's pin to 4583
Withdraw GHS 200 with new pin

--- INVALID PHONE NUMBER ---
Caught expected error: null

--- FINAL WALLET STATES ---
Kwame Mensah (024****456): GHS 5300.00 | Transactions: 3
Joyce Blessing (055****543): GHS 0.00 | Transactions: 0
```

### Answers
* **Why there is no `setBalance()` method:** A wallet's balance requires controlled access and validation, and should only change through business operations (`deposit()`, `withdraw()`, or `transfer()`) that enforce rules like positive amounts and daily limits.
* **Why there is no `getPin()` method:** A PIN is sensitive security data. Exposing it through a getter violates encapsulation by allowing external classes to read or print the user's secret PIN instead of only verifying or updating it securely via `changePin()`.
* **What could go wrong if `balance` were `public`:** Any external code could directly modify the balance (e.g., `wallet.balance = 1000000` or `wallet.balance = -500`), bypassing validation checks, PIN verification, `DAILY_LIMIT` enforcement, and `transactionCount` tracking.

---

## Question 2: Inheritance

### How to Run
```console
javac *.java
java VehicleTest
```

### Output
```console
Registration num: GR-1234-44 | Capacity: 15 | Route : Madina - Circle | 10km Fare: GHS 13.00
Registration num: GW-5678-25 | Capacity: 4 | A/C: true | 10km Fare: GHS 30.00
Registration num: GT-9012-24 | Capacity: 45 | STC | 10km Fare: GHS 65.00
Registration num: GE-3456-26 | Capacity: 35 | VIP Jeoun | Wi-Fi: true | 10km Fare: GHS 142.50
```

### Class Hierarchy Diagram
```text
          Vehicle
     /       |       \
Trotro     Taxi     IntercityBus
                         |
                      VipBus
```

### Compiler Error (Overriding `getRegistrationNumber()` in `Taxi`)
```console
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public final String getRegistrationNumber() {
                        ^
  overridden method is final
Taxi.java:30: error: registrationNumber has private access in Vehicle
        return this.registrationNumber;
                   ^
2 errors
```

### Explanation
`getRegistrationNumber()` in `Vehicle` is declared `final`, which prevents subclasses from overriding it. Additionally, `registrationNumber` is `private` in `Vehicle`, so `Taxi` cannot access it directly and must use the inherited getter instead.

---

## Question 3: Polymorphism

### How to Run
```console
javac *.java
java PayrollTest
```

### Output
```console
--- STAFF DIRECTORY ---
EMP-001 | Kwame Mensah | Salaried | 4500.00
INT-002 | Ama Osei | Intern | 1200.00
HRL-003 | Kofi Boateng | Hourly | 4562.50
COM-004 | Abena Owusu | Commission | 3200.00

--- PAYROLL SUMMARY ---
Total Payroll: GHS 13462.50

--- BONUS BREAKDOWN (Abena Owusu) ---
Default Bonus (10%): GHS 320.00
Custom Bonus (15%): GHS 480.00

--- EMPLOYEE DESCRIPTION ---
Kwame Mensah is on a fixed amount.
Ama Osei is on a fixed amount.
Kofi Boateng worked 175.00 hours.
Abena Owusu made 15000.00 in sales
```

### Answers
* **Compile-time polymorphism:** Shown in `Payroll` through the overloaded methods `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler resolves which method to call at compile time based on the number and types of arguments passed.
* **Run-time polymorphism:** Shown through method overriding of `calculatePay()` and `getRole()` in `HourlyEmployee`, `CommissionEmployee`, and `Intern`, as well as `toString()` in `Employee`. When `Payroll.totalPayroll(Employee[] staff)` calls `e.calculatePay()`, the JVM determines which subclass method to run at runtime.
* **Why each employee prints the correct role in an `Employee[]` array:** Through upcasting, an `Employee` reference can point to any subclass instance. At runtime, Java uses dynamic method dispatch to look up the actual object's class in memory and execute its overridden `getRole()` method rather than `Employee`'s version.

---

## Question 4: Abstraction

### How to Run
```console
javac *.java
java NotificationTest
```

### Output
```console
--- SENDING NOTIFICATIONS ---
SMS
 0244123455
 [Your class starts at 10 AM.]
 0.05
SMS
 0501234567
 [This is a long SMS message des...]
 0.10
Email
 student@ug.edu.gh
 [Your assignment submission was...]
 0.00
Push
 tok_abcdef123456
 [New lecture notes uploaded.]
 0.00
Invalid Recipient
Total Cost: GHS 0.15

--- SCHEDULING NOTIFICATIONS ---
SMS scheduled for 0244123455 at 2026-12-25 09:00
SMS scheduled for 0501234567 at 2026-12-25 09:00
Email scheduled for student@ug.edu.gh at 2026-12-25 09:00
```

### Compiler Error (`new Notification(...)` in `main`)
```console
NotificationTest.java:29: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("02232432", "Test");
                         ^
1 error
```

### Answers
* **Why `new Notification(...)` fails to compile:** `Notification` is declared `abstract` and contains unimplemented abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`). Because it is an incomplete blueprint, Java prevents instantiating it directly with `new`.
* **Why `Notification` is an abstract class while `Schedulable` is an interface:** `Notification` defines the shared core identity, state (`recipient` and `message`), and common sending behavior (`send()`) that all notification types *are* (an "is-a" relationship). `Schedulable` represents an optional capability ("can-do" behavior) that only applies to certain notification types (`SmsNotification` and `EmailNotification`, but not `PushNotification`).

---

## AI Tool Statement
AI tools were used to explain OOP concepts and compiler error messages, and to help verify and format this `README.md`. All Java code was written by me.
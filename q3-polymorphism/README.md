## Question 3: Polymorphism


### Output

```
S001 | Akua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Esi Quaye | Commission | GHS 2750.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Default bonus for Akua Owusu: GHS 400.00
15% bonus for Akua Owusu: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Esi Quaye sold GHS 15000.00
Kwame Addo is on a fixed amount
```
### Compile-time and run-time polymorphism

Compile-time polymorphism is the two calculateBonus() methods in Payroll. They have the same name but different parameters (overloading), so the compiler picks one from the arguments given.

Run-time polymorphism is the overriding of calculatePay() and getRole() in the subclasses. When toString() or totalPayroll() calls them, Java picks the version while the program runs.

Each employee prints the correct role although the array type is Employee[] because the array only holds references of type Employee. The objects themselves are still HourlyEmployee, CommissionEmployee, Intern and so on. Java chooses an overridden method using the actual object, not the type of the reference.

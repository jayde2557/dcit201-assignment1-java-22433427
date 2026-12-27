Jayden Baidoo | 22433427
https://github.com/jayde2557/dcit201-assignment1-java-22433427

Explain why the class has no setBalance() and no getPin(), and what could go wrong if balance were public: 
The class does not have a setBalance() method because the balance should only be changed through approved transactions such as deposits, withdrawals, and transfers. This prevents users from changing their wallet balance directly and bypassing the transaction rules.

There is no getPin() method because the PIN is private and confidential. Allowing other parts of the program to retrieve it could expose the user's security information.

If balance were public, anyone could modify it directly without making a deposit or following withdrawal rules. For example, someone could change their balance to GHS 10,000 without actually depositing money. This would compromise the security and accuracy of the wallet.

QUESTION TWO
EXPECETD OUTPUT:
Reg: GR-1234-24 | Capacity: 15 | Route: Accra-Kasoa
Fare for 20 km: GHS 21.00

Reg: GR-5678-25 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 41.00

Reg: GT-2345-23 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-6789-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 120.00

QUESTION THREE
Expected Output;
Employee Payroll Information
Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Staff ID: EMP002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4750.00
Staff ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 4000.00
Staff ID: EMP004 | Name: Kwame Owusu | Role: Intern | Pay: GHS 1200.00
Total Payroll: GHS 14950.00

Bonus Calculations
10% Bonus for Ama: GHS 500.00
15% Bonus for Ama: GHS 750.00

Employee Descriptions
Ama Mensah is on a fixed amount.
Kojo Asare worked 180.0 hours.
Akosua Boateng made sales of GHS 20000.00.

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an Employee object and calculates a 10% bonus, while the other accepts an Employee object and a percentage.

Runtime polymorphism is demonstrated through method overriding. The `HourlyEmployee`, `CommissionEmployee`, and `Intern` classes override the `getRole()` method. The hourly and commission classes also override `calculatePay()`.

Although the array is declared as `Employee[]`, it contains objects of different subclasses. Java determines the actual object type at runtime and executes the appropriate overridden methods.

The `toString()` method calls `getRole()` and `calculatePay()`, allowing each employee to display their correct role and salary.
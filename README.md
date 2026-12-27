Jayden Baidoo | 22433427
https://github.com/jayde2557/dcit201-assignment1-java-22433427

Question 1
The class does not have a setBalance() method because the balance should only be changed through approved transactions such as deposits, withdrawals, and transfers. This prevents users from changing their wallet balance directly and bypassing the transaction rules.

There is no getPin() method because the PIN is private and confidential. Allowing other parts of the program to retrieve it could expose the user's security information.

If balance were public, anyone could modify it directly without making a deposit or following withdrawal rules. For example, someone could change their balance to GHS 10,000 without actually depositing money. This would compromise the security and accuracy of the wallet.

Expected Output:
Initial Deposits
Valid deposit: true
Invalid deposit: false

Withdrawals
Wrong PIN withdrawal: false
Successful withdrawal: true

Transfer
Transfer to Kojo: true

Additional Withdrawal Tests
Withdrawal above balance: false
Withdrawal above daily limit: false

PIN Change
Change PIN: true

Invalid Phone Number Test
Caught exception: Phone number must be 10 digits starting with 0.

Final Wallet Details
Ama Mensah (024****567): GHS 7000.00
Kojo Asare (055****543): GHS 2000.00

Transaction Counts
Ama: 3
Kojo: 1

QUESTION TWO
EXPECETD OUTPUT:
Reg: GR-1234-24 | Capacity: 15 | Route: Accra-Kasoa
Fare for 20 km: GHS 21.00

Reg: GR-5678-25 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 40.80

Reg: GT-2345-23 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-6789-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 120.00

Response:
    Vehicle
    /   |    \
    /   |     \
Trotro   Taxi   IntercityBus
                    |
                    |
                VipBus

Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
In java, a final method cannot be overridden by its subclasses. The `getRegistrationNumber()` method in Vehicle is declared as final.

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
Kwame Owusu is on a fixed amount.

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an Employee object and calculates a 10% bonus, while the other accepts an Employee object and a percentage.

Runtime polymorphism is demonstrated through method overriding. The HourlyEmployee, `CommissionEmployee`, and `Intern` classes override the `getRole()` method. The hourly and commission classes also override `calculatePay()`.

Although the array is declared as `Employee[]`, it contains objects of different subclasses. Java determines the actual object type at runtime and executes the appropriate overridden methods.

The `toString()` method calls `getRole()` and `calculatePay()`, allowing each employee to display their correct role and salary.

Question 4
Expected Output:

Channel: SMS | Recipient: 0241234567 | Message: Payment of 3300 received from ... | Cost: GHS 0.05
Channel: Email | Recipient: jay@j.edu | Message: Your registration has been suc... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have a new notification fr... | Cost: GHS 0.00
Failed: Invalid recipient for SMS.
Channel: SMS | Recipient: 0559876543 | Message: Yo Kelvin. Mum sent me your nu... | Cost: GHS 0.10

Total Notification Cost: GHS 0.15
SMS is scheduled for 2027-01-05 09:00 to 0241234567
Email is scheduled for 2027-01-05 09:00 to jay@j.edu
SMS is scheduled for 2027-01-05 09:00 to 0559876543

Response:
Error: Notification is abstract; cannot be instantiated


The error occurs because Notification is an abstract class. Abstract classes cannot be used to create objects directly. They are designed to act as parent classes for other classes.

Notification also contains abstract methods such as getChannel(), isValidRecipient() and getCost(). Subclasses must provide implementations for these methods before their objects can be created.

Notification is an abstract class because SMS, email and push notifications share common properties and behaviour. They all have a recipient, a message, getters and a send() method. The abstract class allows these shared features to be written once while requiring each subclass to implement its own channel, recipient validation and cost calculations.

Schedulable is an interface because scheduling is a capability that some notification types support. It declares the schedule(String dateTime) method without providing the actual implementation. SmsNotification and EmailNotification implement this interface, while PushNotification does not because it is not required to support scheduling.
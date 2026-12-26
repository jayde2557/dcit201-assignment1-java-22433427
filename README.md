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
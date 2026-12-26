Jayden Baidoo | 22433427
https://github.com/jayde2557/dcit201-assignment1-java-22433427

Explain why the class has no setBalance() and no getPin(), and what could go wrong if balance were public: 
The class does not have a setBalance() method because the balance should only be changed through approved transactions such as deposits, withdrawals, and transfers. This prevents users from changing their wallet balance directly and bypassing the transaction rules.

There is no getPin() method because the PIN is private and confidential. Allowing other parts of the program to retrieve it could expose the user's security information.

If balance were public, anyone could modify it directly without making a deposit or following withdrawal rules. For example, someone could change their balance to GHS 10,000 without actually depositing money. This would compromise the security and accuracy of the wallet.
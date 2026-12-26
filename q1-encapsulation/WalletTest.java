//Jayden Baidoo | 22433427, Q1 - Encapsulation
public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Asare", "0559876543", "5678");

        System.out.println("Initial Deposits");

        System.out.println("Valid deposit: " + wallet1.deposit(10000));
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));

        System.out.println("\nWithdrawals");

        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

        System.out.println("\nTransfer");

        System.out.println("Transfer to Kojo: " + wallet1.transfer(wallet2, 2000, "1234"));

        System.out.println("\nAdditional Withdrawal Tests");

        System.out.println("Withdrawal above balance: " + wallet1.withdraw(8000, "1234"));
        System.out.println("Withdrawal above daily limit: " + wallet1.withdraw(2500, "1234"));

        System.out.println("\nPIN Change");

        System.out.println("Change PIN: " + wallet1.changePin("1234", "4321"));

        System.out.println("\nInvalid Phone Number Test");

        try {
            MoMoWallet wallet3 = new MoMoWallet("Kofi Mensah", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        System.out.println("\nFinal Wallet Details");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nTransaction Counts");
        System.out.println("Ama: " + wallet1.getTransactionCount());
        System.out.println("Kojo: " + wallet2.getTransactionCount());
    }
}

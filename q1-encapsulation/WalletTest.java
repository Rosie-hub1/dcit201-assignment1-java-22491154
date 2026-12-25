// Name: Rosemary Adjei
// Student ID: 22491154
// Question: 1-Encapsulation

public class WalletTest {
    public static void main(String[] args){
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Mensah", "0559876543", "5678");

        System.out.println("Valid deposit: " + wallet1.deposit(2000));
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));
        System.out.println("Successful withdrawal: " + wallet1.withdraw(500, "1234"));
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 300, "1234"));
        System.out.println("Withdrawal above balance: " + wallet1.withdraw(2000, "1234"));
        System.out.println("Negative withdrawal: " + wallet1.withdraw(-100, "4321"));
        System.out.println("Transfer to same wallet: " + wallet1.transfer(wallet1, 100, "4321"));
        System.out.println("Transfer to null wallet: " + wallet1.transfer(null, 100, "4321"));
        System.out.println("Invalid new PIN: " + wallet1.changePin("4321", "123"));

        wallet1.deposit(5000);
        System.out.println("Daily limit exceeded: " + wallet1.withdraw(4500, "1234"));
        System.out.println("PIN changed: " + wallet1.changePin("1234", "4321"));
        System.out.println("Wrong old PIN: " + wallet1.changePin("1234", "1111"));

        try {
            MoMoWallet wallet3 = new MoMoWallet("John Mensah", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            MoMoWallet wallet4 = new MoMoWallet("Peter Mensah", "0245556667", "123");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }
        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }

}

// Name: Kwaku Opoku Adomako
// Student ID: 22443566
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 800 with correct PIN: " + ama.withdraw(800, "1234"));
        System.out.println("Transfer 1000 from Ama to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to the same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Kofi withdraws 5000 (more than balance): " + kofi.withdraw(5000, "5678"));
        // Ama has already used 1800 of the 5000 limit and still has 6200
        System.out.println("Ama withdraws 3500 (breaks daily limit): " + ama.withdraw(3500, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("9999", "4321"));
        System.out.println("Change PIN to 12 (too short): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN correctly: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw 50 with old PIN: " + ama.withdraw(50, "1234"));
        System.out.println("Withdraw 50 with new PIN: " + ama.withdraw(50, "4321"));

        try {
            new MoMoWallet("Esi Owusu", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Esi Owusu", "0551112222", "11");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
    }
}
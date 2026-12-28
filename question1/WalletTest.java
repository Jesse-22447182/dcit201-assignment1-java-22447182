public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet alice = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet bob = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        boolean validDeposit = alice.deposit(6000.0);
        System.out.println("Valid deposit (6000.0 on Alice): " + validDeposit);

       
        boolean invalidDeposit = alice.deposit(-50.0);
        System.out.println("Invalid deposit (-50.0 on Alice): " + invalidDeposit);


        boolean wrongPinWithdraw = alice.withdraw(200.0, "9999");
        System.out.println("Withdraw with wrong PIN: " + wrongPinWithdraw);



        boolean validWithdraw = alice.withdraw(3000.0, "1234");
        System.out.println("Successful withdrawal (3000.0): " + validWithdraw);


        boolean transferOk = alice.transfer(bob, 1500.0, "1234");
        System.out.println("Transfer Alice -> Bob (1500.0): " + transferOk);


        boolean overBalanceWithdraw = bob.withdraw(5000.0, "4321");
        System.out.println("Withdraw larger than balance (Bob): " + overBalanceWithdraw);


        boolean overDailyLimit = alice.withdraw(600.0, "1234");
        System.out.println("Withdraw breaking daily limit (Alice): " + overDailyLimit);

   
        boolean pinChanged = bob.changePin("4321", "8888");
        System.out.println("PIN change (Bob): " + pinChanged);

        try {
            new MoMoWallet("Invalid User", "12345", "1111");
            System.out.println("Invalid phone number test failed (no exception)");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        
        System.out.println("\nFinal Wallet States:");
        System.out.println(alice);
        System.out.println(bob);
    }
}
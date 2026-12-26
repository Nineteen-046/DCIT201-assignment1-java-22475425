// Name: Ayitey Joseph Nartey | Student ID: 22475425 | Question 1
public class WalletTest {
    public static void main(String[] args){
        MoMoWallet Joseph = new MoMoWallet("Joseph Ayitey","0241234567","4532");
        MoMoWallet Delali = new MoMoWallet("Delali Boateng","0245563245","1234");

        System.out.println("Valid deposit of 7000: " + Joseph.deposit(7000));
        System.out.println("Invalid deposit of -50: " + Joseph.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + Joseph.withdraw(100,"0000"));
        System.out.println("Transfer 300 to Delali: " + Joseph.transfer(Delali,300,"4532"));
        System.out.println("Transfer to null: " + Joseph.transfer(null,10,"4532"));
        System.out.println("Transfer to same wallet: " + Joseph.transfer(Joseph, 10, "4532"));
        System.out.println("Delali withdraws more than balance: " + Delali.withdraw(1000, "1234"));
        System.out.println("Withdraw 4800 (breaks daily limit): " + Delali.withdraw(4800, "1234"));
        System.out.println("Change PIN to 12 (too short): " + Joseph.changePin("4532","12"));
        System.out.println("Change PIN with wrong old PIN: " + Joseph.changePin("0000","1234"));
        System.out.println("Change PIN to 4321: " + Joseph.changePin("4532","4321"));
        System.out.println("Withdraw with old PIN: " + Joseph.withdraw(10,"4532"));

        try{
            new MoMoWallet("Bad Number","12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("Joseph's transactions: " + Joseph.getTransactionCount());
        System.out.println("Delali's transactions:  " + Delali.getTransactionCount());
        System.out.println(Joseph);
        System.out.println(Delali);


    }

}

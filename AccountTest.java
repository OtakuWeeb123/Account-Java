public class AccountTest {
    public static void main(String[] args) {
        
        SavingsAccount sa01 = new SavingsAccount();
        sa01.balance = 1000.0;
        sa01.name = "Rafa";
        sa01.interestRate = (0.02);

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000.0;
        sa0002.name = "Rain";

        sa01.displayCustomer();
        sa0002.displayCustomer();
    }
}

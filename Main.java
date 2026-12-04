public class Main {
    public static void main(String[] args) {
        Bank_Account account = new Bank_Account("Hrishi", 6767, 0);

        account.deposit(5);
        account.withdraw(2);

        System.out.println(account);
    }
}
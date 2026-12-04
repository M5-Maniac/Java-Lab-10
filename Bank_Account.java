public class Bank_Account {

    public String name;
    private int num;
    private int bal;
    private static int accounts;

    public Bank_Account(){

        this.name = "";
        this.num = 0;
        this.bal = 0;
        accounts++;
        
    }

    public Bank_Account(String name, int num, int bal){
        
        this.name = name;
        this.num = num;
        this.bal = bal;
        accounts++;
    }

    public String toString(){
        return "Account holder: " + this.name + ", balance = $" + this.bal;
    }

    public void withdraw(int amt) {
        if (this.bal > amt) {
            this.bal -= amt;
        }
    }

    public void deposit(int amt) {
        this.bal += amt;
    }

    public static int getActCnt() {
        return accounts;
    }
}
public class SavingsAccount implements  Accounts{
    private int balance;
    SavingsAccount(int startingBalance){
        this.balance = startingBalance;
    }
    @Override
    public void DepositeMoney(int Amount) {
        balance+=Amount;
        System.out.println("amount deposited");
    }

    @Override
    public void WithDrawMoney(int amount) {
        if(amount>20000){
            System.out.println("cannot withdraw more than 20000");
            return;
        }
        else if(balance<amount){
            System.out.println("their is no enough balance");
            return;
        }
        balance -= amount;
        System.out.println("amount withdrawed");

    }

    @Override
    public int CheckBalance() {
       return balance;
    }
}

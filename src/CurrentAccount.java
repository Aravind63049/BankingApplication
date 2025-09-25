public class CurrentAccount implements  Accounts {
    private int balance;

    CurrentAccount(int statringBlance) {
        this.balance = statringBlance;
    }

    @Override
    public void DepositeMoney(int Amount) {
        balance += Amount;
        System.out.println("amount deposited");
    }

    @Override
    public void WithDrawMoney(int amount) {
        if(balance<amount){
            System.out.println("their is no enough balance");
            return;
        }
        balance -= amount;
        System.out.println("amount is withdraw");

    }

    @Override
    public int CheckBalance() {
        return balance;
    }
}

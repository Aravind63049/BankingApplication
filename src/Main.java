
public class Main {
    public static void main(String[] args) {
        SavingsAccount obj = new SavingsAccount(0);
        CurrentAccount obj1 = new CurrentAccount(0);
        obj.DepositeMoney(500000);
        obj.WithDrawMoney(22000);
        System.out.println(obj.CheckBalance());
        obj1.DepositeMoney(500000);
        obj1.WithDrawMoney(22000);
        System.out.println(obj1.CheckBalance());


    }
}

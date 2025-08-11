import java.util.ArrayList;
import java.util.List;
public class Bank {
    private List<Account> accounts = new ArrayList<>();
    public void addAccount(Account account){
        accounts.add(account);
        System.out.println("Account added succsfully");
    }
    public Account findAccount(String accountNumber){
        for(Account acc : accounts){
            if(acc.getAccountNumber().equals(accountNumber)){
                return acc;
            }
        }
        System.out.println("Account Not found.");
        return null;
    }
    public void transferfund(String fromAccountNumber, String toAccountNumber, double amount){
        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);
        if(null != fromAccount && null != toAccount){
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);
            System.out.println("Transferred " + amount + "from" + fromAccountNumber + "to " + toAccountNumber);
        }
    }
}

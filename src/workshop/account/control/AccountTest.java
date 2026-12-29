package workshop.account.control;
import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		
		try {
			Account account = new Account();
			account.setAcctId("221-22-3477");
			account.setCustId("A1100");
			account.deposit(100000);
			account.withdraw(210000);
			
			System.out.println("고객 번호: "+ account.getCustId());
			System.out.println("계좌 번호: "+account.getAcctId());
			System.out.println("잔액: "+account.getBalance());
			
	
			Account account2 = new Account("A1100","221-22-3477", 100000);
			System.out.println(account2);
		}catch (InsufficientBalanceException e) {
			// TODO: handle exception
			System.err.println("Error "+ e.getMessage());
		}

	}

}

package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account {
	private String custId;
	private String acctId;
	private int balance;
	public Account(String custId, String acctId, int balance) {
		setAcctId(acctId);
		setCustId(custId);
		this.balance=balance;
	}
	public Account() {}
	public String getCustId() {
		return custId;
	}
	public void setCustId(String custId) {
		this.custId = custId;
	}
	public String getAcctId() {
		return acctId;
	}
	public void setAcctId(String acctId) {
		this.acctId = acctId;
	}
	public int getBalance() {
		return balance;
	}
	public void deposit(int amount) {
		this.balance+=amount;
		
	}
	public void withdraw(int amount) throws InsufficientBalanceException {
		if(amount > this.balance) {
			throw new InsufficientBalanceException("잔액 부족", this.balance);
		
		}
		this.balance-=amount;
	}
	@Override
	public String toString() {
		return acctId+", "+custId+", "+balance;
	}
	



}

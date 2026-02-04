
public class BankAccount {
	private String owner; // 계좌주 이름
	private int balance; // 은행잔고
	
	public BankAccount() {
		this("모름", -1);
	}
	public BankAccount(String owner, int balance) {
		this.owner = owner;
		this.balance = balance;
	}

	public void setOwner(String owner) {this.owner = owner;}
	public String getOwner() {return owner;}
	
	public void setBalance(int balance) {this.balance = balance;}
	public int getBalance() {return balance;}
	
	public String toString() {
		String str = "";
		
		str += getOwner() + "     " + getBalance() + "     ";
		return str;
	}
	public void deposit(int in) {
		setBalance(getBalance() + in);
	}
	public void withdraw(int out) throws NegativeBalanceException { //출금
		
		if(out > balance) {
			throw new NegativeBalanceException();
		}
		else {
			setBalance(getBalance() - out);
		}
		
		
	}
}

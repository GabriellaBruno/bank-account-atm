/* 
 * Gabriella Bruno
 * Project 3 
 * Title: BankAccount.java
 * Description: class representing an  atm machine
 * Date: 12/5/24
 */
public class BankAccount {
	
	//instance variables
	private double balance;
	private boolean isSavingsAccount;
	private String accountNumber;
	private double fees;
	
	//default constructor
	public BankAccount() {
		balance = 0.0;
		isSavingsAccount = false;
		accountNumber = "";
		fees = 0.0;
	}
	
	//overloaded constructor
	public BankAccount(double b, boolean s, String aN) {
		balance = b;
		isSavingsAccount = s;
		accountNumber = aN;
	}
	
	//get and set methods
	public double getBalance() {
		return balance;
	}
	public void setBalance(double b) {
		balance = b;
	}
	
	public boolean getIsSavingsAccount() {
		return isSavingsAccount;
	}
	public void setIsSavingsAccount(boolean s) {
		isSavingsAccount = s;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String aN) {
		accountNumber = aN;
	}
	
	public double getFees() {
		return fees;
	}
	public void setFees(double f) {
		fees = f;
	}
	
	//toString - change account type 
	public String toString() {
		String x;
		if (isSavingsAccount == true) {
			x = "Account Number: " + accountNumber + "\nAccount Type: Savings" + "\nBalance: " + balance + "\nFees Accrued: " + fees;
		} else {
			x = "Account Number: " + accountNumber + "\nAccount Type: Checking" + "\nBalance: " + balance + "\nFees Accrued: " + fees;
		}
		return x;
	}
	
	//methods
	public void deposit(double d) {
		balance = balance + d;
	}
	
	public boolean withdraw(double w) {
		if (balance - w >= 0) {
			balance = balance - w;
			return true;
		} else {
			fees = fees + 25;
			return false;
		}
	}
	
	public void resetFees() {
		fees = 0.0;
	}
	
}//end class

/* 
 * Gabriella Bruno
 * Project 3 
 * Title: AccountDriver.java
 * Description: atm menu and corresponding outputs
 * Date: 12/5/24
 */

import java.util.Scanner;

public class AccountDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner k = new Scanner(System.in);
		
		BankAccount myBankAccount = new BankAccount(5000, false, "123456");
		
		System.out.println("Welcome to our Automated Teller Machine!");
		
		int choice;
		
		int counter = 0;
		
		do {
			System.out.println("\nPlease select from the menu options below:\n"
					+ "1 -- Display Account Information\n"
					+ "2 -- Make a withdraw\n"
					+ "3 -- Make a deposit\n"
					+ "4 -- Reset fees to zero\n"
					+ "0 -- EXIT");
			choice = k.nextInt();
			
			if (choice == 1) {
				System.out.println(myBankAccount.toString());
				
			} else if (choice == 2) {
				System.out.println("How much would you like to withdraw?");
				double amount = k.nextDouble();
				if (myBankAccount.withdraw(amount) == true) {
					System.out.println("SUCCESS \nYou withdrew $" + amount + " Your new balance is: " + myBankAccount.getBalance());
				} else {
					System.out.println("ERROR - insufficient funds.\nA fee has been added to your account.");
				}
				
			} else if (choice == 3) {
				System.out.println("How much would you like to deposit?");
				double amount = k.nextDouble();
				myBankAccount.deposit(amount);
				System.out.println("SUCCESS \nYou deposited $" + amount + " Your new balance is: " + myBankAccount.getBalance());
				
			} else if (choice == 4) {
				if (counter >= 1) {
					System.out.println("You have already used your one-time fee reset.");
				} else {
					myBankAccount.resetFees();
					System.out.println("As a one time courtesy, we have removed the fees associated with your account.");
					counter++;
				}
				
			} else if (choice == 0) {
				System.out.println("Good bye.");
				
			} else {
				System.out.println("Error, please enter a valid menu option.");
			}
		} while (choice != 0);
		
	}//end main
}//end class

/*
 * console output:
 * 
Welcome to our Automated Teller Machine!

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
1
Account Number: 123456
Account Type: Checking
Balance: 5000.0
Fees Accrued: 0.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
2
How much would you like to withdraw?
3000
SUCCESS 
You withdrew $3000.0 Your new balance is: 2000.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
1
Account Number: 123456
Account Type: Checking
Balance: 2000.0
Fees Accrued: 0.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
3
How much would you like to deposit?
100
SUCCESS 
You deposited $100.0 Your new balance is: 2100.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
1
Account Number: 123456
Account Type: Checking
Balance: 2100.0
Fees Accrued: 0.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
2
How much would you like to withdraw?
2200
ERROR - insufficient funds.
A fee has been added to your account.

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
1
Account Number: 123456
Account Type: Checking
Balance: 2100.0
Fees Accrued: 25.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
4
As a one time courtesy, we have removed the fees associated with your account.

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
1
Account Number: 123456
Account Type: Checking
Balance: 2100.0
Fees Accrued: 0.0

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
2
How much would you like to withdraw?
2110
ERROR - insufficient funds.
A fee has been added to your account.

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
4
You have already used your one-time fee reset.

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
5
Error, please enter a valid menu option.

Please select from the menu options below:
1 -- Display Account Information
2 -- Make a withdraw
3 -- Make a deposit
4 -- Reset fees to zero
0 -- EXIT
0
Good bye. 
 * 
 */

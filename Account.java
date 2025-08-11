package day5.task;
import java.util.*;
public class Account {
	
	private double balance;
	
	private List<String> transactionHistory;
	
	public Account() {
		this.balance=0;
		this.transactionHistory=new ArrayList<>();
	}
	//deposit 
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			
			transactionHistory.add("\ndeposited "+amount);
			System.out.println(amount +" deposited successfully");
			
		}else {
			System.out.println("invalid deposit amount");
		}
	}
	//withdraw
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
			
			transactionHistory.add("\nwithdrawal "+amount);
			System.out.println("withdraw successfull");
		}
		else {
			System.out.println("invalid withdraw amount or insufficient funds");
		}
	}
	//transaction history
	public void transaction() {
		if(transactionHistory.isEmpty()) {
			System.out.println("no transaction till now");
		}
		else {
			for(String tran:transactionHistory) {
				System.out.println(tran);
			}
		}
	}
	public static void main(String[] args) {
	    Account a=new Account();
	   Scanner s=new Scanner(System.in);
	   int choice;
	   do {
	   
	   System.out.println("enter the choice \n 1.is for deposit \n 2.is for withdraw \n 3.is for transaction history \n 4.is for exit");
	    choice=s.nextInt();
	   double amount;
	   switch(choice) {
	   case 1:
		   System.out.println("enter deposit amount");
		   a.deposit(amount=s.nextDouble()); break;
	   
	  case 2:
		  System.out.println("enter withdrawal amount");
		   a.withdraw(amount=s.nextDouble());  break;
		   
	  case 3:
		  a.transaction();
		  break;
	   
	   case 4:
		   System.out.println("exiting....."); break;
		   
		   default:System.out.println("invalid option");
	}
	   } while(choice!=4);
	   }

}

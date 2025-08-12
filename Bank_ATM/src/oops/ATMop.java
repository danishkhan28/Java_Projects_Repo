package oops;

import java.util.HashMap;
import java.util.Scanner;

public class ATMop {
	float balance;
	Scanner sc=new Scanner(System.in);
	HashMap<Integer, Data> map = new HashMap<>();
	ATMop(){
		System.out.println("Welcome to out ATM");
		other_account();
	}

	
	public void menu(Data obj) {
		System.out.println("******     *******      *******     *******");
		System.out.println("1--> Check Balance");
		System.out.println("2--> Withdraw Amount");
		System.out.println("3--> Deposit Amount");
		System.out.println("4--> Check Other Account");
		System.out.println("5--> Exit");
		System.out.println("******     *******      *******     *******");
		System.out.println("Carefully enter a valid Number from above menu");
		System.out.println("******     *******      *******     *******");
		
		int x = sc.nextInt();
		if(x==1) {
		check_balance(obj);
		
		}
		else if(x==2) {
			withdraw(obj);
		}
		else if(x==3) {
			deposit(obj);
		}
		else if(x==4) {
			other_account();
		}
		else if(x==5) {
			System.out.println("Thank you for Visiting!!!!");
			menu(obj);
		}
		else {
			System.out.println("Please enter a valid Number");
			menu(obj);
		}
	}
// Adding method to check Balance.
	public void check_balance(Data obj) {
		System.out.println("Your Current Account Balance is :- "+balance);
		menu(obj);
	}
// Adding method for Withdrawal
	public void withdraw(Data obj) {
		System.out.println("Enter your Amount");
		float a = sc.nextFloat();
		if(a>obj.balance) {
			System.out.println("Insufficient Account Balance");
		}else {
			obj.balance = obj.balance-a;
			System.out.println("Your updates balance is :- "+obj.balance);
		}
		menu(obj);
	}
// Adding method for Deposit
	public void deposit(Data obj) {
		System.out.println("Enter your Amount");
		float a = sc.nextFloat();
		obj.balance = obj.balance+a;
		System.out.println("Your updates balance is :- "+obj.balance);
		menu(obj);
	}
	
//Adding Method for other Account	
	public void other_account() {
		System.out.println("Enter yout PinCode");
		int pincode = sc.nextInt();
		if(map.containsKey(pincode)== true) {
			Data obj = map.get(pincode);
			menu(obj);
		}                                  //here we are not creating new object but ,the object we are having putting that to obj variable.
			else {                         //pincode entered by user, we are checking its object if its there in map, then we are putting it in obj.
	System.out.println("Please create your account first");
	System.out.println("Set your Pin");
	int pin = sc.nextInt();
	Data obj = new Data();
	map.put(pin, obj);
	menu(obj);
			}
			
		}	
	}


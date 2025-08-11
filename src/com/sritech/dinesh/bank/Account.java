package com.sritech.dinesh.bank;

public abstract class Account {
	private String accountNumber;
	private String accountHolder;
	private double balance;
	public Account(String accountNumber,String accountHolder,double balance){
		this.accountNumber=accountNumber;
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	public String getAccountNumber(){
		return accountNumber;
	}
	public String getAccountHolder(){
		return accountHolder;
	}
	public double getBalance(){
		return balance;
	}
	public void deposit(double amount){
		if(amount>0){
			balance=balance+amount;
			System.out.println("Deposited:"+amount);
		}
		else{
			System.out.println("Invalid Deposit Amount");
		}
	}
	public void withdraw(double amount){
		if(amount>0&&amount<=balance){
			balance=balance-amount;
			System.out.println("Withdrawn:"+amount);
		}
		else{
			System.out.println("insufficient balance");
		}
	}
	public abstract void calaculateIntrest();
	protected void setBalance(double balance){
		this.balance=balance;
	}
}


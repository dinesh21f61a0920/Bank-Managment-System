package com.sritech.dinesh.bank;

public class CurrentAccount extends Account {
	private static final double OVERDRAFT_LIMIT=5000;
	public CurrentAccount(String accountNumber,String accountHolder,double balance){
		super(accountNumber, accountHolder, balance);
	}
	@Override
	public void calaculateIntrest() {
		System.out.println("no intrest for Current Account.");
		
	}
	public void withdraw(double amount){
		if(amount>0 && getBalance()-amount >=-OVERDRAFT_LIMIT){
			setBalance(getBalance()-amount);
			System.out.println("withdrawn:"+amount);
		}
		else{
			System.out.println("Overdraft Limit Exceed");
		}
	}
	
}

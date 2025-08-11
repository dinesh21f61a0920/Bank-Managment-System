package com.sritech.dinesh.bank;

public class SavingsAccount extends Account{
	private static final double INTREST_RATE=0.04;
	public SavingsAccount(String accountNumber,String accountHolder,double balance){
		super(accountNumber, accountHolder, balance);
	}
	@Override
	public void calaculateIntrest() {
		double intrest=getBalance()*INTREST_RATE;
		deposit(intrest);
		System.out.println("Intrest added:"+intrest);
	}
}


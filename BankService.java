package com.wipro.bank.service;

import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;

public class BankService {
	private static final float String = 0;
	public boolean validateData(float principal, int tenure, int age, String gender) {
		try{
			if (principal < 500.0) {
				throw new BankValidationException();
			}
			if (tenure != 5 && tenure != 10) {
				throw new BankValidationException();
			}
			if (!(gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female"))){
				throw new BankValidationException();
			}
			if((age < 1) && (age > 100)) {
				throw new BankValidationException();

			}
			
				return true;
		
		}catch (BankValidationException e) {
			System.out.println("Caught: " + e.getMessage());
		}
		finally {
			System.out.println("Done");
		}
		return false;
	}
	public void calculate(float principal,int tenure,int age,String gender) {
		if (validateData(principal, tenure, age, gender) ){
	
			
			RDAccount rd = new RDAccount(tenure, principal);
		
			rd.setInterest(age, gender);
			
			float maturityInterest = rd.calculateInterest();
			
			System.out.println(maturityInterest);
			
			float totalPrincipleDeposited = rd.calculateAmountDeposited();
			
			System.out.println(totalPrincipleDeposited);
	
			System.out.println(rd.calculateMaturityAmount(totalPrincipleDeposited, maturityInterest));
		
	}
}
}
package com.wipro.bank.acc;

public abstract class Account {
	int tenure;
	float principal;
	float rateOfInterest;
	public void setInterest(int age,String gender) {
		this.rateOfInterest=rateOfInterest;
		if (gender.equalsIgnoreCase("Male")&& age<=60) {
			rateOfInterest=9.8f;
		}
		else if (gender.equalsIgnoreCase("Male")&& age>=60) {
			rateOfInterest=10.5f;
			}
		else if (gender.equalsIgnoreCase("Female")&& age<=58) {
			rateOfInterest=10.2f;
		}
		else if (gender.equalsIgnoreCase("Female")&& age>=58) {
			rateOfInterest=10.8f;
		}
		System.out.println("Rate of Interest:"+" "+rateOfInterest);
	}
	public float calculateMaturityAmount(float totalprincipleDeposited,float maturityInterest) {
		return totalprincipleDeposited + maturityInterest;
	}
	public abstract float calculateInterest();
	public abstract float calculateAmountDeposited();
}

package com.wipro.bank.acc;

public class RDAccount extends Account {
	public RDAccount(int tenure,float principal) {
		this.tenure = tenure;
		this.principal = principal;
	}
	public float calculateAmountDeposited() {
		return principal * tenure * 12;
	}
	public float calculateInterest() {
		float p=principal;
		float r=rateOfInterest;
		float n=4.0f;
		float t=tenure/12;
		return (float) (p * (Math.pow((1 + r/n), n * t) - 1));
	}

}

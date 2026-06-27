package com.wipro.bank.main;

import java.util.Scanner;

import com.wipro.bank.service.BankService;

public class MainClass {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int tenure = sc.nextInt();
		
		float principal = sc.nextFloat();
		
		int age = sc.nextInt();
		
		String gender = sc.next();
		
		System.out.println("Tenure: " + tenure);
		
		System.out.println("Principal: " + principal);
		
		System.out.println("Age: " + age);
		
		System.out.println("Gender: " + gender);
		
		BankService bs = new BankService();
		
		bs.calculate(principal, tenure, age, gender);
		
	}
}
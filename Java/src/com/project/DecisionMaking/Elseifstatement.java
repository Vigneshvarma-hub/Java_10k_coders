package com.project.DecisionMaking;

public class Elseifstatement {
	public static void main(String[] args) {
		int age = 18;
		
		if(age == 18) {
			System.out.println("Eligible for Vote");
		} else if (age >= 10) {
			System.out.println("Not Eligible For Vote");
		} else if (age <= 10) {
			System.out.println("You are a Kid");
		} else {
			System.out.println("Default");
		}
	}

}

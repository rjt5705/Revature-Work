package src.com.banking.utility;

import java.util.Scanner;

public class InputUtility {
	private static final Scanner sc = new Scanner(System.in);
	
	public static int getInt(String str) {
		while(true) {
			try {
				System.out.print(str);
				int n = sc.nextInt();
				sc.nextLine();
				return n;
			} catch (Exception e) {
				System.out.println("Please Insert an Integer");
				sc.nextLine();
			}
		}
	}
	
	public static String getString(String str) {
		while(true) {
			try {
				System.out.print(str);
				String n = sc.nextLine().trim();
				if(n.isBlank()) {
					System.out.println("Please Insert a String");
					continue;
				}
				return n;
			} catch (Exception e) {
				System.out.println("Please Insert an String");
			}
		}
	}
	
	public static double getDouble(String str) {
		while(true) {
			try {
				System.out.print(str);
				double n = sc.nextDouble();
				sc.nextLine();
				return n;
			} catch (Exception e) {
				System.out.println("Please enter a valid number.");
				sc.nextLine();
			}
		}
			
	}
	
	public static long getLong(String prompt) {
	    while (true) {
	        try {
	        	System.out.print(prompt);
	        	long n = sc.nextLong();
	            return n;
	        } catch (java.util.InputMismatchException e) {
	            System.out.println("Please enter a valid number.");
	            sc.nextLine();
	        }
	    }
	}
}

/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a first name and last name with a space in the middle.");
		String input = sc.nextLine();
		int l = input.length();
		int s = input.indexOf(" ");
		System.out.println("Your last name is" + input.substring(s,l));


		
	}
}

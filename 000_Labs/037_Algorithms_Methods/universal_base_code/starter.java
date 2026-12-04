/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] x = new int[100];
		for(int i = 0; i < x.length; i++ ){
			x[i] = (int)(Math.random()*100)+1;
		}

		BaseClass a = new BaseClass();
		a.toStringArray(x);
		System.out.println("-----------------------------------");
		System.out.println("Average: "+a.getArrayAverage(x));
		System.out.println("Maximum: "+a.getArrayMax(x));
		System.out.println("Minimum: "+a.getArrayMin(x));
		
	}
}

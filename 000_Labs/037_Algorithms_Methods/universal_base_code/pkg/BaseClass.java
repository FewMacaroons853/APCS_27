/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	int example = 0;

	public BaseClass() {
	}
	public void toStringArray(int [] x){
		int a = x.length;
		for(int i = 0; i < a; i++){
			System.out.println(x[i]);
		} 
	}
	public int getArrayAverage(int [] x){
		int a = x.length;
		int c = 0;
		for(int i = 0; i < a; i++){
			c += x[i];
		}
		return c/a;
	}
	public int getArrayMax(int [] x){
		int max = Integer.MIN_VALUE;
		for(int i=0; i<x.length; i++){
			if(x[i]>max){
				max = x[i];
			}
		}
		return max;
	}
	public int getArrayMin(int [] x){
		int min = Integer.MAX_VALUE;
		for(int i=0; i<x.length; i++){
			if(x[i]<min){
				min = x[i];
			}
		}
		return min;
	}

}


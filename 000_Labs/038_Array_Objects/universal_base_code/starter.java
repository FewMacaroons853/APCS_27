/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] warriors = new Warrior[100];
		Wizard[] wizards = new Wizard[100];

		for (int i = 0; i < 100; i++) {
			warriors[i] = new Warrior();
			wizards[i] = new Wizard();
		}

		int w = 0;
		int z = 0;

		while (w < 100 && z < 100) {
			wizards[z].attack(warriors[w]);
			warriors[w].attack(wizards[z]);
 			if(warriors[w].isDead()){
            	w++;
       		}
			if(wizards[z].isDead()){
				z++;
			}
			if(w >= 100){
				break;
			}
		}

		if(z >= 100){
			System.out.println("Warriors win! " + (100 - w) + " warriors left standing.");
		} 
		else{
			System.out.println("Wizards win! " + (100 - z) + " wizards left standing.");
		}
	}
}

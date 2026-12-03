/*
 *	Author:  Karen Avagyan
 *  Date: 11/17
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] x = new Wizard[100];
		Warrior[] y = new Warrior[100];
		int w = 0;  
        int r = 0;

		for(int i = 0; i < 100; i++){
			x[i] = new Wizard();
			y[i] = new Warrior();
		}

        while(w < 100 && r < 100){
            x[w].attack(y[r]);

            if(y[r].isDead()){
                r++;                   
            } 
			else{
                y[r].attack(x[w]);      
                if(x[w].isDead()){
                    w++;               
                }
            }
        }

        if(r == 100){
            System.out.println("Wizards won with " + (100 - w) + " left in their army");
        } 
		else{
            System.out.println("Warriors won with " + (100 - r) + " left in their army");
        }

	}
}

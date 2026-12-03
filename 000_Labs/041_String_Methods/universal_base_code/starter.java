/*
 *	Author:  Karen Avagyan
 *  Date: 12/3
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a first name and last name with a space in the middle:");
		String a = sc.nextLine();

		int x = a.indexOf(" ");
		String b = a.substring(x);
		System.out.println("The last name is: " + b);
		
	}
}

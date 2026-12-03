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

		System.out.println("Enter a word: ");
		String a = sc.nextLine();

		System.out.println("Letter by letter: ");
		for (int i = 0; i < a.length(); i++) {
			System.out.print(i + " ");
			System.out.println(a.substring(i, i + 1));
		}

	}
}

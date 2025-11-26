package demo;

import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x, y, sum;
		System.out.println("Enter two numbers");
		x = sc.nextInt();
		y = sc.nextInt();
		sum = x + y;
		System.out.println("Sum of two numbers=" + sum);

	}

}

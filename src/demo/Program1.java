package demo;

import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a, b, mul;
		System.out.println("Enter two numbers:");
		a = sc.nextInt();
		b = sc.nextInt();
		mul = a * b;
		System.out.println("Multiplication of two numbers=" + mul);

	}

}

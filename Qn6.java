package week1workshop;

import java.util.Scanner;

public class Qn6 {

	public static void main(String[] args) {
		   Scanner input = new Scanner(System.in);
		   double Celsius = input.nextDouble();
		   System.out.println(" Enter the temperature Celsius: ");
		   
		   double Fahrenheit = Celsius  * 9/5 + 32;
		   
		   System.out.println("temperature in Fahrenheit: " + Fahrenheit);
		   
		   input.close();
	}

}

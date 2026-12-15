//Cale Belford
import java.util.Scanner;
public class CalculatorPractice1{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);

System.out.println("Enter a number: ");
int num1 = scan.nextInt();
System.out.println("Enter a second number: ");
int num2 = scan.nextInt();
int sum = num1 + num2;
int difference = num1 - num2;
int product = num1 * num2;
int quotient = num1 / num2;
System.out.println("Here are your requested calculations:");
System.out.println("-------------------------------------");
System.out.println(num1 + " + " + num2 + " = " + sum);
System.out.println(num1 + " - " + num2 + " = " + difference);
System.out.println(num1 + " * " + num2 + " = " + product);
System.out.println(num1 + " / " + num2 + " = " + quotient);
}
}

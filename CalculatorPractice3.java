//Cale belford
import java.util.Scanner;
import java.util.Random;
public class CalculatorPratice3{
public static Scanner scan = new Scanner(System.in);
public static void main(String[] args){
String ans;
do{
System.out.println("Would you like to answer a math question, y/n?");
ans = scan.next();
if(ans.equalsIgnoreCase("n")){
System.out.println("K, byeee.");
System.exit(0);
}
System.out.println("Enter the type of question you want to answer: (+, -, *, /, %):");
char op = scan.next().charAt(0);
Random rand = new Random();
int num1 = rand.nextInt(10) + 1;
int num2 = rand.nextInt(10) + 1;
if( op == '+'){
add(num1, num2);
}else if( op == '-'){
minus(num1, num2);
}else if( op == '*'){
multiply(num1, num2);
}else if( op == '/'){
divide(num1, num2);
}else if( op == '%'){
mod(num1, num2);
}
}while(ans.equalsIgnoreCase("y"));
} public static void add(int a, int b){
System.out.println(a+" + "+b+" = "+(a+b));
}public static void minus(int a, int b){
System.out.println(a+" - "+b+" = "+(a-b));
}public static void multiply(int a, int b){
System.out.println(a+" * "+b+" = "+(a*b));
}public static void divide(int a, int b){
System.out.println(a+" / "+b+" = "+(a/b));
}public static void mod(int a, int b){
System.out.println(a+" % "+b+" = "+(a%b));
}
}

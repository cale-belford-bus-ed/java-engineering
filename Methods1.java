//Cale Belford
import java.util.Scanner;
public class MethodPractice{
public static Scanner scan = new Scanner(System.in);
public static void main(String[] args){
System.out.println("Enter three numbers seperated by returns: ");
int a = scan.nextInt();
int b = scan.nextInt();
int c = scan.nextInt();
System.out.println("your average plus 50 equals: " + avg(a,b,c));
System.out.println("Enter two more numbers seperated by returns, i will check if the second
is a multiple of the first.");
int d = scan.nextInt();
int e = scan.nextInt();
multiple(d,e);
System.out.println("How many pumpkins would you like to purchase?");
int f = scan.nextInt();
pumpkin(f);
System.out.println("Your total is $" + pumpkin(f));
} public static int avg(int a, int b, int c){
int opt = ((a + b + c)/3 +50);
return opt;
} public static void multiple(int a, int b){
if( b % a == 0){
System.out.println("true");
}else{
System.out.println("false");
}
} public static double pumpkin(int a){
double price = (a * 7)*1.05;
return price;
}
}

//Cale Belford
import java.util.Scanner;
public class IfElsePractice1{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("Are you a teenager? Enter your age: ");
int UserAge = scan.nextInt();
if(UserAge < 20){
if (UserAge > 12){
System.out.println("You are a teenager!");
}
}
System.out.println("Enter a positive number.");
System.out.println("I will check if it is even");
int UserNum = scan.nextInt();
if(UserNum > 0){
if(UserNum % 2 == 0){
System.out.println("Your Number is positive and even");
}else{
System.out.println("Your number is positive but not even");
}
}
System.out.println("Enter username: ");
String user = scan.next();
System.out.println("Enter password: ");
String pass = scan.next();
if(user .equals("student")){
if(pass .equals("java123")){
System.out.println("Login Successful!");
}else{
System.out.println("Wrong Password.");
}
}else{
System.out.println("Unknown user.");
}
}
}

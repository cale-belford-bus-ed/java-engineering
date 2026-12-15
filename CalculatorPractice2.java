//Cale Belford
import java.util.Scanner;
public class CalculatorPractice2{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("Welcome to the Baby Calculator!");
System.out.println("-------------------------------");
System.out.println("Enter your first digit for calculation (as a double): ");
double FD = scan.nextDouble();
System.out.println("Enter your second digit for calculation(as a double): ");
double SD = scan.nextDouble();
System.out.println("Enter your operation ( +, -, *, /, or avg)");
String Op = scan.next();
if( Op .equals("+")){
System.out.println( FD + SD);
} else if( Op .equals("-")){
System.out.println( FD - SD );
}else if( Op .equals("*")){
System.out.println( FD * SD);
} else if (Op .equals("/")){
System.out.println( FD / SD);
} else if ( Op .equals("avg")){
double sum = FD + SD;
double avg = sum / 2;
System.out.println(avg);
} else{
System.out.println("That's not an operator");
}
}
}

//Cale Belford
import java.util.Scanner;
public class ScannerObjectPractice1{
public static void main(String[] args){
//Scan create the object
Scanner scan = new Scanner(System.in);
//Ask for info and assign to variables using scanner
System.out.println("What is your room number?");
int roomNum = scan.nextInt();
System.out.println("How many students are in your class?");
int studNum = scan.nextInt();
System.out.println("What is the name of the class you are in?");
String className = scan.next();
System.out.println("What is the grade average for your class?");
double avg = scan.nextDouble();
//Print values
System.out.println("Our room number is " + roomNum);
System.out.println("There are " + studNum + " students in the classroom right now");
System.out.println("This class is called " + className);
System.out.println("The class average is " + avg);
//Number 2
System.out.println("Enter your name");
String name = scan.next();
System.out.println("Enter your birthyear");
int year1 = scan.nextInt();
System.out.println("Enter your dogs name");
String name2 = scan.next();
System.out.println("Enter the year you got them");
int year2 = scan.nextInt();
System.out.println("Enter your other dogs name");
String name3 = scan.next();
System.out.println("Enter the year you got them");
int year3 = scan.nextInt();

//Print variables
System.out.println("your name is " + name + " and you were born in " + year1);
System.out.println("your dog's name is " + name2 + " and you got them in " +year2);
System.out.println("your other dog's name is " + name3 + " and you got them in " + year3);
}//ends main
}//ends class

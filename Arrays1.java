//Cale Belford
import java.util.Scanner;
public class JavaPractice7{
public static void main(String[] args){
String [] names = {"Cale", "Preston", "Olivia"};
for(int i = 0; i < 3; i++){
System.out.println(names[i] + " is the best");
}
Scanner scan = new Scanner(System.in);
int [] rans = {12, 45, 22, 7, 5, 11, 14, 48, 49, 33};
System.out.println("Enter a number 1 - 50: ");
int user = scan.nextInt();
for(int a = 0; a < 10; a++){
System.out.print(rans[a] + " ");
}
for( int j = 0; j < 10; j++){
if(rans[j] == user){
System.out.println();
System.out.println(user + " is found in the data set, and is in position " + j);
}
}
}
}

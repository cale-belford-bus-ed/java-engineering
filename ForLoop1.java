//Cale Belford
import java.util.Scanner;
public class ForLoopPractice3{
public static void main(String[] args){
int sum = 0;
for(int i = 1; i<=100;i++){
sum += i;
}
System.out.println("Sum: " + sum);
System.out.println("Avg: " + (sum/100));
for(int a = 0; a <= 200; a++){
if(a % 2 == 0){
System.out.println(a);
}
}
Scanner scan = new Scanner(System.in);
System.out.println("Enter a name: ");
String name = scan.next();
for( int c = 0; c < name.length(); c++){
char letter = name.charAt(c);
System.out.print(letter + " ");
}
System.out.println();
for(int d = name.length()-1; d >= 0; d--){
char e = name.charAt(d);
System.out.print(e);
}
}
}

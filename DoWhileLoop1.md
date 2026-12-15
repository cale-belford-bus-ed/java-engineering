//Cale Belford
import java.util.Scanner;
public class JavaPractice6C{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
int num = 0;
do{
System.out.println(num);
num = num+1;
}while(num <= 100);
int guess;
do{
System.out.println("Enter an even integer:");
guess = scan.nextInt();
}while((guess % 2) != 0);
System.out.println("Good job.");
System.out.println("What is 6 + 6?");
System.out.println("a) 4");
System.out.println("b) 8");
System.out.println("c) 12");
System.out.println("d) 16");
char ans;
do{
ans = scan.next().charAt(0);
if(ans != 'c'){
System.out.println("Wrong, Keep trying!");
}
if(ans == 'c'){
System.out.println("You did it!");
}
}while(ans != 'c');
}
}

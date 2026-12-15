import java.util.Scanner;
public class IncrementDecrement1{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
//number 1
System.out.println("Enter a positive number: ");
int n = scan.nextInt();
int count = 10;
while(count <= n){
System.out.println(count);
count+=10;
}
}
}

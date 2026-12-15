//Cale Belford
import java.util.Scanner;
public class IncrementDecrement2{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
double tuition = 10000.00;
int count = 0;
while(count <= 9){
System.out.println(" Tution for year "+ (count + 1) + " is " + tuition);
count++;
tuition = (tuition * .05)+tuition;
}
}
}

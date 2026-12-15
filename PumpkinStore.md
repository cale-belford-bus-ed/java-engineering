//Cale Belford
import java.text.DecimalFormat;
import java.util.Scanner;
public class PumpkinStore{
public static Scanner scan = new Scanner(System.in);
public static void main(String[] args){
int numpump = numPumpkins();
String sizepump = sizePumpkins();
double price = pricePumpkins(sizepump);
double subtotal = subtotalPumpkins(numpump, price);
double salestax = salestaxPumpkins(subtotal);
finaltotalPumpkins(numpump, sizepump, price, subtotal, salestax);
} public static int numPumpkins(){
System.out.println("How many pumpkins would you like?");
return scan.nextInt();
} public static String sizePumpkins(){
System.out.println("What size pumpkins would you like to buy? We offer small, medium, and
large.");
return scan.next();
} public static double pricePumpkins(String a){
if( a .equals("small")){
return 2.0;
} else if( a .equals("medium")){
return 10.0;
}else if( a .equals("large")){
return 25.0;
}else{
System.out.println("You did not enter a valid size.");
System.exit(0);
return 0;
}
} public static double subtotalPumpkins(int a, double b){
double c = a * b;
return c;
} public static double salestaxPumpkins( double a){
double b = (a * 1.07) - a;
double c = Math.round( b * 100.0 ) /100.0;
return c;
} public static void finaltotalPumpkins(int a, String b, double c, double d, double e){
DecimalFormat f = new DecimalFormat(".00");
System.out.println("Thank you for your purchase of " + a + " " + b + " pumpkin(s).");
System.out.println("Each " + b + " pumpkin costs $" + f.format(c));
System.out.println("Subtotal: $" + f.format(d));
System.out.println("Sales tax: $" + f.format(e) );

System.out.println("Final Total: $" + f.format(d+e));
}
}

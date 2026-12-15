//Cale Belford
import java.util.*;
import java.text.DecimalFormat;
public class ThanksGivingMealProj{
public static Scanner scan = new Scanner(System.in);
public static Random rand = new Random();
public static DecimalFormat f = new DecimalFormat(".00");
public static void main(String[] args){
System.out.println("Welcome to the Thanksgiving meal generator!");
System.out.println("-------------------------------------------");
String entree = Entree();
String sides = Sides();
String dessert = Dessert();
double subtotal = Subtotal(entree, sides, dessert);
double tax = tax(subtotal);
Final(entree, sides, dessert, subtotal, tax);
} public static String Entree(){
System.out.println("Are you a vegetarian?(yes or no)");
String a = scan.next();
String entree = "null";
if(a .equals("yes")){
entree = "Butternut Squash Ravioli";
}if(a .equals("no")){
int b = rand.nextInt(3)+1;
if( b == 1 ){
entree = "Turkey";
}else if(b == 2){
entree = "Chicken";
}else if (b == 3){
entree = "Ham";
}
}
return entree;
} public static String Sides(){
System.out.println("How many sides would you like?(1, 2, or 3)");
int a = scan.nextInt();
String sides = "null";
if( a == 1 ){
sides = "Green beans";
}else if(a == 2){
sides = "Green beans and mashed potatoes";
}else if(a == 3){
sides = "Green beans, Mashed potatoes, and Cranberries";
}

return sides;
} public static String Dessert(){
String[] options = {"Pumpkin Pie","Pecan Pie","Chocolate Cake","Cherry Pie","Brownies"};
for( int i = 0; i < 5; i++){
System.out.print(options[i] + ", ");
}
System.out.println();
System.out.println("Which option would you like?(Enter their position, -1 for no dessert)");
int b = scan.nextInt();
String dessert = "null";
if(b > 0){
for (int i = 0; i < 7; i++){
if((b == i)){
dessert = options[i-1];
}
}
}else{
dessert = "none";
}
return dessert;
}
public static double Subtotal(String a, String b, String c){
double d;
if(a .equals("Butternut Squash Ravioli")){
d = 5.0;
}else{
d = 6.0;
}
double e;
if(b .equals( "Green beans")){
e = 1.0;
}else if( b .equals("Green beans and mashed potatoes")){
e = 2.0;
}else{
e = 3.0;
}
double f;
if((c .equals("Pumpkin Pie"))||(c.equals("Cherry Pie"))||(c.equals("Pecan Pie"))){
f = 5.0;
}else if(c .equals("none")){
f = 0.0;
}else{
f = 5.0;
}

double subtotal = d + (e*2.0) + f;
return subtotal;
} public static double tax(double a){
double tax = (a *1.04);
return (tax - a);
} public static void Final( String a, String b, String c, double d, double e){
System.out.println("Here is your Thanksgiving meal!");
System.out.println("-------------------------------");
System.out.println("Entree: " + a );
System.out.println("Sides: " + b);
System.out.println("Dessert: " + c);
System.out.println("Subtotal " + f.format(d));
System.out.println("Tax: " + f.format(e));
System.out.println("Final Total: " + f.format(d + e));
}
}

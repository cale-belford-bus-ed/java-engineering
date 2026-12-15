//Cale Belford
package OOP;
import java.util.*;
public class CarLot{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("Welcome to the car lot:");
System.out.println("We will help you choose the best car for you!");
System.out.println("---------------------------------------------");
Car car1 = new Car("HondaCivic","white", 10000, "sedan");
Car car2 = new Car("ToyotaCorrola","grey", 5000, "sedan");
Car car3 = new Car("ToyotaCamry","dark grey", 10000, "sedan");
Car car4 = new Car("ChevySonic","black", 5000, "sedan");
Car car5 = new Car("ToyotaTacoma","brown", 10000, "truck");
Car car6 = new Car("FordF150","tan", 5000, "truck");
Car car7 = new Car("FordRaptor","red", 10000, "truck");
Car car8 = new Car("ToyotaTundra","orange", 5000, "truck");
Car car9 = new Car("ChevyTahoe","yellow", 10000, "SUV");
Car car10 = new Car("FordEscape", "green", 5000, "SUV");
Car car11 = new Car("MiniCooper","blue", 10000, "SUV");
Car car12 = new Car("PTCruiser","navy", 5000, "SUV");
System.out.println("These are the cars that meet your criteria:");
Car[] carslot = {car1, car2, car3, car4, car5, car6, car7, car8, car9, car10, car11, car12};
for(int i = 0; i < 12; i++){
carslot[i].listprint();
}
System.out.println();
System.out.println("What model car would you like?(sedan, truck, SUV)");
String usermodel = scan.next();
System.out.println("These are the cars that meet your criteria:");
for(int i = 0; i < 12; i++){
if((carslot[i].getModel()).equals(usermodel)){
carslot[i].listprint();
}
}
System.out.println();
System.out.println("Would you like a 5000 or 10000 dollar car?");
int userprice = scan.nextInt();
System.out.println("These are the cars that meet your criteria:");
for(int i = 0; i < 12; i++){
if((carslot[i].getModel()).equals(usermodel)){
if(carslot[i].getPrice()==(userprice)){

carslot[i].listprint();
}
}
}
System.out.println();
System.out.println("Which car would you like to buy?(Type as shown)");
String username = scan.next();
for(int i = 0; i < 12; i++){
if((carslot[i].getName()).equals(username)){
carslot[i].buy();
}
}
}
}

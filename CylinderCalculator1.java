//Cale Belford
import java.util.Scanner;
public class CylinderCalculator1{
public static void main(String [] args){
//create the object
Scanner scan = new Scanner(System.in);
//Ask for info and scan using scanner object
System.out.println("Enter a val for radius: ");
double rad = scan.nextDouble();
System.out.println("Enter a val for height: ");
double hei = scan.nextDouble();
//make calculations
double pi = Math.PI;
double circ = rad * rad * pi;
double vol = circ * hei;
//Round using Math.round
double roundedCirc = Math.round(circ * 100.0) / 100.0;
double roundedVol = Math.round(vol * 100.0) / 100.0;
//Print results
System.out.println(" Circle Area: " + circ);
System.out.println(" Cylinder Volume: " + vol);
System.out.println(" Circle Rounded Area: " + roundedCirc);

System.out.println(" Cylinder Rounded Volume: " + roundedVol);
}
}

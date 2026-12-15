//Cale Belford
package OOP;
public class Car{
//Instance variables
private String name;
private String color;
private int price;
private String model;
// default constructor
public Car(){
name = "none";
color = "white";
price = 5000;
model = "sedan";
}
public Car(String a, String b, int c, String d){
name = a;
color = b;
price = c;
model = d;
}
public int getPrice(){
return price;
}
public String getModel(){
return model;
}
public String getName(){
return name;
}
public void buy(){
System.out.println("Yay! you bought a " + color + " " + model + " for " + price +" dollars");
}
public void listprint(){
System.out.println(name);
}
}

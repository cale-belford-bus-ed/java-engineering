//Cale Belford
import java.util.Scanner;
public class ChooseYourOwnAdventure{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("Hello! Let's start your adventure! Enter your name and the scenario will
start!");
String name = scan.next();
System.out.println("Your hiking in the woods, when you stumbled upon an angry bear. How
will you handle the situation? Will you run or try and fight?");
String Q1 = scan.next();
if(Q1 .equals("fight")){
System.out.println("There is a stick and a rock nearby, which will you fight with?");
String Q2a = scan.next();
if(Q2a .equals("stick")){
System.out.println("Will you stab with the stick or swing it?");
String Q3a = scan.next();
if(Q3a .equals("stab")){
System.out.println("Congratualtions, " + name + ", you stabbed the bear with the stick
and killed it! You survived!");
} else{
System.out.println("Oh, " + name + ", the bear took the swing and ate you, that's
unfortunate.");
}
}else{
System.out.println("Will you throw the rock at the bear or will you try and get close
enough to hit it in the head?(type throw or hit)");
String Q3b = scan.next();
if(Q3b .equals("throw")){
System.out.println("Oh no " + name + ", the rock bounced right off the bears fat
stomach and he ate you, thats unfortunate.");
}else{
System.out.println("Oh no " + name + ", you got too close and the bear ate you before
you got a chance to hit him, thats unfortunate.");
}
}
}else{
System.out.println("Will you run to climb up a tree, or down the nearest road?(type road or
tree)");
String Q2b = scan.next();
if(Q2b .equals("tree")){
System.out.println("When you get up the tree, will you call for help?");
String Q3c = scan.next();
if(Q3c .equals("yes")){

System.out.println("Oh no " + name + ", the bear heard you and clawed the tree

down to eat you, that's unfortunate.");

}else{
System.out.println("Good choice " + name + ", staying quiet made the bear wander

off and now you can get down to leave, Congrats, you survived!");

}
} else{
System.out.println("The bear is on your heels, you made it to the road and there is a
skateboard or a bike, which will you choose?");
String Q3d = scan.next();
if(Q3d .equals("skateboard")){
System.out.println("You dont know how to ride a skateboard " + name + "! You

crashed and the bear ate you, that's unfortunate.");

}else{
System.out.println("You rode the bike down the road and the bear got tired. Great job

" + name + "! You survived!");

}
}
}
}
}

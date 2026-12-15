import java.util.*;
public class GameofChance{
public static void main(String[] args){
System.out.println("Hello! Welcome to the game of chance!");
System.out.println("-------------------------------------");
System.out.println("In this game, you will guess the outcomes of a 4 colored spinner, coin flip,
and 6 sided die...");
Scanner scan = new Scanner(System.in);
Random rand = new Random();
System.out.println("-------------------------------------");
System.out.println("What is your guess for the coin flip?");
int g1 = 0;
String a = scan.next();
if (a.equals("H")){
g1 = 1;
}else if(a.equals("T")){
g1 = 2;
}else{
System.out.println("Not an answer choice, your are disqualfiied!");
}
System.out.println("What is your guess for the four colored spinner?(R = 1, B = 2, G = 3, Y =
4)");
int g2 = scan.nextInt();
if(g2 > 4 || g2 < 1){
System.out.println("Not a valid answer, you are disqualified");
}
System.out.println("What is your guess for the dice roll?");
int g3 = scan.nextInt();
int a1 = rand.nextInt(1,3);
int a2 = rand.nextInt(1,5);
int a3 = rand.nextInt(1,7);
if(a1 == 1){
System.out.println("The coin flipped heads");
}else{
System.out.println("The coin flipped tails");
}
if(a2 == 1){
System.out.println("The spinner spun red");
}else if( a2 == 2 ){
System.out.println("The spinner spun blue");
}else if( a2 == 3 ){
System.out.println("The spinner spun green");

}else{
System.out.println("The spinner spun yellow");
}
System.out.println("The dice rolled " + a3);
System.out.println("--------------------------------");
int TrueCounter = 0;
if(g1 == a1){
System.out.println("You guessed the coin correctly");
TrueCounter = TrueCounter + 1;
}else{
System.out.println("You guessed incorrectly on the coin");
}
if(a2 == g2){
System.out.println("You guessed the spinner correctly");
TrueCounter = TrueCounter + 1;
}else{
System.out.println("Sorry you guessed the spinner incorrectly");
}
if(a3 == g3){
System.out.println("You guessed the dice roll correctly!");
TrueCounter = TrueCounter + 1;
}else{
System.out.println("Sorry, you guessed the dice roll incorrectly");
}
System.out.println("---------------------------------------");
System.out.println("The results are in...");
if(TrueCounter == 3){
System.out.println("Wow, you guessed all the correctly! Amazing job!");
}else if( TrueCounter == 2){
System.out.println("Woah, you guessed 2 right, pretty good!");
}else if( TrueCounter == 1){
System.out.println("Okay, you guess one right, that's alright I guess");
}else{
System.out.println("you suck.");
}
}
}

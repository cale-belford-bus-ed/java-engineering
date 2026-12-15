//Cale Belford
import java.util.*;
public class ArrayListProject{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("Welcome to the Word Scramble Solver!");
ArrayList<String> rans = new ArrayList<String>();
rans.add("exhibition");
rans.add("composer");
rans.add("final");
rans.add("quota");
rans.add("snuggle");
rans.add("coffee");
rans.add("grudge");
rans.add("possible");
int index = (int)(Math.random()*8);
String guessword = rans.get(index);
ArrayList<String> ochars = new ArrayList<String>();
for(int i = 0; i < guessword.length(); i++){
ochars.add(guessword.substring(i, i+1));
}
ArrayList<String> chars = new ArrayList<String>();
int a = ochars.size();
for(int i = 0; i < a; i++){
index = (int)(Math.random()*ochars.size());
String spef = ochars.get(index);
chars.add(spef);
ochars.remove(spef);
}
int guesses = 5;
while( guesses > 0){
System.out.print("Scrambled Word: ");
for(int i = 0; i < chars.size(); i++){
System.out.print(chars.get(i));
}
System.out.println();
System.out.println("Guesses: " + guesses);
System.out.print("Your Guess: ");
String guess = scan.next();
if(guess.equals(guessword)){
System.out.println("Congrats! you guessed it!");
System.exit(0);
}else{
guesses--;

}
}
}}

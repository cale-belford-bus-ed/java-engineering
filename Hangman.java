//Cale Belford 
package OOP;
import java.util.*;
public class Hangman{
    private String words[] = {"potato","shoes","window","train","pickle"};
    private String mysteryword;
    private int numguess;
    private String usersee;
    private String guessedlet;
public Hangman(){
    int rannum =(int)(Math.random()*5);
    mysteryword = words[rannum];;
    numguess = 0;
    for(int i = 0; i < mysteryword.length()-1;i++){
        usersee = usersee + "*";
    }
    guessedlet = "";
} 
public String replaceAt(String str, int position, String replacement) {
    return str.substring(0, position) + replacement + str.substring(position + 1);
}
public void userguessed(char str){
      String str2 = "" + str;
        if(mysteryword.contains(str2)){
            int count = 0;
            for(int i = 0; i < mysteryword.length(); i++){
            String str3 = "" + mysteryword.charAt(i);
                if(str3.equals(str2)){
                    count++;
                }
            }
            while(count > 0){
                usersee = replaceAt(usersee, mysteryword.indexOf(str),str2);
                count--;
            }
        }else{
            numguess--;
        }
    guessedlet = guessedlet + str;
}
public int getNumGuess(){
    return numguess;
}public void printinfo(){
    System.out.println(usersee);
    System.out.println("You have "+ numguess + " guesses left");
    System.out.println("Guessed letters: "+ guessedlet);
}
}

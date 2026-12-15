//Cale Belford
import java.util.*;
public class RecursionPractice{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("Enter a word: ");
String userword = scan.next();
System.out.print("Vowels: " + countVowels(userword, 0));
}public static int countVowels(String a, int b){
if(a.length() == 0){
return b;
}else{
if(a.substring(0,1).equals("a") || a.substring(0,1).equals("e") || a.substring(0,1).equals("i") ||
a.substring(0,1).equals("o") || a.substring(0,1).equals("u")){
return countVowels(a.substring(1),b+1);
}else{
return countVowels(a.substring(1), b);
}
}
}
}

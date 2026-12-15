//Cale Belford
import java.util.*;
public class JavaPracticeArray{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
Random rand = new Random();
ArrayList<String>words = new ArrayList<String>();
words.add("Hello");
words.add("I");
words.add("am");
words.add("Cale");
words.add("!");
System.out.println(words);
ArrayList<Integer> nums = new ArrayList<Integer>();
for(int i = 0; i < 5; i++){
nums.add(rand.nextInt(10)+1);
}//used chatgpt to debug
System.out.println("Enter an integer 1 - 10");
int user = scan.nextInt();
if(nums.contains(user)){
System.out.println("Yes");
}else{
System.out.println("No");
}
System.out.println(nums);
ArrayList<Integer> nums2 = new ArrayList<Integer>();
for (int j = 0; j < 10; j++){
nums2.add(rand.nextInt(50)+1);
}
System.out.println(nums2);
System.out.println("The greatest value in the array is " + Collections.max(nums2) + ".");
System.out.println("It is located at position " + nums2.indexOf(Collections.max(nums2)));
}
}

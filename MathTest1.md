//Cale Belford
import java.util.Scanner;
import javax.swing.JOptionPane;
public class JavaPractice6A3{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
int count = 0;
int CAnsC = 0;
int ICAnsC = 0;
while(count<10){
int num1 = (int)(Math.random() * 10);
int num2 = (int)(Math.random() * 10);
int CAns = num1 + num2;
String answerString = JOptionPane.showInputDialog("What is " + num1 + " + " +
num2 + "?");
int answer = Integer.parseInt(answerString);
if(answer == CAns){
CAnsC = CAnsC + 1;
}else{
ICAnsC = ICAnsC + 1;
}
count = count + 1;
}
JOptionPane.showMessageDialog(null,"Correct: " + CAnsC + " Incorrect: " + ICAnsC);
}
}

//Cale Belford
import java.util.Random;
public class FlickerPhraseIncomplete{
public static void main( String[] args )throws InterruptedException{
Random rng = new Random();
int r;
for ( int i=0; i<100000; i++ ){
r = 1 + rng.nextInt(5);
// Write five if statements here, the first one is done for you

if(r == 1){
first();
}else if( r == 2 ){
second();
}else if( r == 3 ){
third();
}else if( r == 4 ){
fourth();
}else if( r == 5 ){
fifth();
}
}

System.out.println("April showers bring May flowers.");
}
public static void first()throws InterruptedException{
System.out.print("April \r");

Thread.sleep(1000);
}
public static void second()throws InterruptedException{
System.out.print(" showers \r");

Thread.sleep(1000);
}
public static void third()throws InterruptedException{
System.out.print(" bring \r");

Thread.sleep(1000);
}

public static void fourth()throws InterruptedException{
System.out.print(" May \r");

Thread.sleep(1000);
}
public static void fifth()throws InterruptedException{
System.out.print(" flowers\r");

Thread.sleep(1000);
}
}

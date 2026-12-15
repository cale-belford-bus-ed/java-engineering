//Cale Belford
import java.util.*;
public class PraticeDo{
public static void main(String[] args){
Random rand = new Random();
double [] [] nums = { //Number 1
{ 1.4, 2.7, 3.9},
{ 5.1, 4.4, 3.9},
{ 1.2, 1.8, 1.6}
};
System.out.println(sumColumn(nums , 2));
int [] [] binary = new int [4] [4]; //Number 2
for(int i = 0; i < binary.length; i ++){
for(int j = 0; j < binary[i].length; j ++){
binary [i] [j] = rand.nextInt(2);
System.out.print(binary[i][j] + " ");
}
System.out.println();
}
int colmax = 0;
int rowmax = 0;
int colmaxind = 0;
int rowmaxind = 0;
int temprowmax = 0;
int tempcolmax = 0;
for(int a = 0; a < binary.length; a++){
for( int b = 0; b < binary[a].length; b++){
temprowmax += binary[a] [b];
}
if(temprowmax > rowmax){
rowmax = temprowmax;
rowmaxind = a;
}
temprowmax = 0;
}
System.out.println("first row index with most 1's : " + rowmaxind);
int d = 0;
for(int c = 0; c > binary[d].length; c++){
for(d = 0; d < binary.length; d++){
tempcolmax += binary [d] [c];
}
if(tempcolmax > colmax){

colmax = tempcolmax;
colmaxind = c;
}
tempcolmax = 0;
}
System.out.println("first column index with most 1's : " + colmaxind);
double [] [] nums2 = { //Number 2
{3.8,4,7,8},
{5,2,8,9},
{3.1,6,4.5,8},
{1,9.7,7,8}
};
for( int e = 0; e < nums2.length; e++ ){
for( int f = 0; f < nums2[e].length; f++){
System.out.print(nums2 [e] [f] + " ");
}
System.out.println();
}
int [] nums2LargestLoc = locateLargest(nums2);
System.out.println("Row of Largest number: " + nums2LargestLoc[0]);
System.out.println("Column of Largest number: " + nums2LargestLoc[1]);
} public static double sumColumn( double [] [] m, int columnIndex){ //Number 1
double sum = 0;
for(int i = 0; i < m.length; i++){
sum += m [i] [columnIndex];
}
return sum;
} public static int[] locateLargest( double [] [] a){ // Number 3
double tempmaxnum = 0;
double maxnum = 0;
int maxcol = 0;
int maxrow = 0;
for(int i = 0; i < a.length; i++){
for(int j = 0; j < a[i].length; j++){
if(a [i] [j] > maxnum){
maxnum = a [i] [j];
maxcol = j;
maxrow = i;
}
}
}
int[] numsloc = {maxrow, maxcol};
return numsloc;

}}

//Cale Belford
import java.util.*;
public class ConnectFour{
public static void main (String [] args){
char [] [] board = new char [6] [7];
Scanner scan = new Scanner(System.in);
char player = 'R';
printBoard(board);
while(checkBoard(board)){
System.out.println("Which column would you like to drop in? (" + player + ")");
int playerselect = scan.nextInt();
updateBoard(board, playerselect, player);
printBoard(board);
if(player == 'R'){
player = 'Y';
}else{
player = 'R';
}
if(checkDraw(board)){
System.out.println("The games a draw.");
System.exit(0);
}
}
if(player == 'R'){
player = 'Y';
}else{
player = 'R';
}
System.out.println(player + " player won.");
} public static char [] [] updateBoard(char [] [] oboard, int column, char disk){
int bottom = 0;
for(int i = 0; i < oboard.length; i++){
if( (oboard [i] [column]) == '\u0000' ){
bottom = i;
}else{
break;
}
}
oboard [bottom] [column] = disk;
return oboard;
}public static void printBoard(char [] [] board){
for(int i = 0; i < board.length; i++){
for(int j = 0; j < board[i].length; j++){

System.out.print(board [i] [j] + "|");
}
System.out.println();
}
}public static boolean checkBoard( char [] [] board){
//horizontal
for(int i = 0; i < board.length ; i++){
for(int j = 0; j < board[i].length -3 ; j++){
if(board[i] [j] == board [i] [j+1] && board[i] [j+ 1] == board[i] [j+2] && board[i] [j+2] ==
board[i] [j+3] && board[i] [j + 2] != '\u0000'){
return false;
}
}
}
//vertical
for(int a = 0; a < board.length -3;a++){
for(int b = 0; b < board[a].length; b++){
if(board[a] [b] == board[a+1] [b] && board[a+1] [b] == board[a+2] [b] && board[a+2] [b] ==
board[a+3] [b] && board[a+1] [b] != '\u0000'){
return false;
}
}
}
//backwards diagonal
for(int c = 0; c < board.length - 3; c++){
for(int d = 0; d < board[c].length -3; d++){
if(board[c] [d] == board [c+1] [d+1] && board [c+1] [d+1] == board [c+2] [d+2] && board
[c+2] [d+2] == board[c+3] [d+3] && board[c+1] [d+1] != '\u0000'){
return false;
}
}
}
//forwards diagonal
for(int e = board.length-1; e > 3; e--){
for( int f = 0; f < board[e].length-3; f++){
if( board [e] [f] == board[e-1] [f+1] && board [e-1] [f+1] == board [e-2] [f+2] && board [e-2]
[f+2] == board [e-3] [f+3] && board [e-1] [f+1] != '\u0000'){
return false;
}
}
}
return true;
}public static boolean checkDraw (char [] [] board){
int count = 0;

for(int i = 0; i < board.length; i++){
for(int j = 0; j < board[i].length; j++){
if(board [i] [j] != '\u0000'){
count++;
}
}
}
if(count == 42){
return true;
}else{
return false;
}
}
}

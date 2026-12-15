import java.util.Scanner; //import scanner objects
import javax.swing.JOptionPane; //import pop-up objects
public class GolfGameCalculatorAdvanced{ //start class
public static void main(String[] args){ //starts main method
//Determine function
String function = JOptionPane.showInputDialog("Which function would you like to use?
ScoreTracker or RoundAnalyzation");
//ScoreTracker
//Create scanner object
Scanner scan = new Scanner(System.in);
//Score Tracker functions
if ( function .equals("ScoreTracker")){
// choose course
Object[] courses = {"Maple Ridge", "Calloway Gardens"};
int course = JOptionPane.showOptionDialog(
null,
"Which course are you playing?",
"Course",
JOptionPane.YES_NO_CANCEL_OPTION, // defines what kind of options there are
JOptionPane.QUESTION_MESSAGE,
null, // no special icon
courses, //what each button is i.e seperate course
courses[0] // default selected option
);
//Maple Ridge functions
//collect data
if(course == 0){
int MCoursePar = 72;
int[] MScore = new int [18];
boolean[] MGR = new boolean[18];
boolean[] MFH= new boolean[18];
int[] MPutts = new int[18];

int ovrMFairwaysTrueCount = 0;
int ovrMGreenRegTrueCount = 0;
int MRawScore = 0;
int OvrMPutts = 0;
for (int i = 0; i <= 17; i++){
//take data in arrays using i to create variables
int j = i+1;
System.out.println("Enter your score for hole " + j + ": ");
MScore[i] = scan.nextInt();
System.out.println("Green in Regulation? (type true or false) ");
MGR[i] = scan.nextBoolean();
System.out.println("Fairway hit? (type true or false)");
MFH[i] = scan.nextBoolean();
System.out.println("How many putts did you take?");
MPutts[i] = scan.nextInt();
//calculate totals
//boolean counter for total greens hit in regulation
boolean[] OvrMGreenReg = { MGR[i]};
for (boolean b : OvrMGreenReg){
if (b) {
ovrMGreenRegTrueCount++;
}
}
boolean[] OvrMFairways = {MFH[i]};
for (boolean b: OvrMFairways){
if (b) {
ovrMFairwaysTrueCount++;
}
}
MRawScore += MScore[i];
OvrMPutts += MPutts[i];
}
int MAdjustedScore = MRawScore - MCoursePar;

// print stats

System.out.println("Here is your Maple Ridge Round Overview!");
System.out.println("----------------------------------------");
System.out.println("Raw score: " + MRawScore);
if ( MAdjustedScore > 0){
System.out.println("Adjusted score: +" + MAdjustedScore);
} else if ( MAdjustedScore <= 0){
System.out.println("Adjusted score: " + MAdjustedScore);
}
System.out.println("Greens hit in regulation: " + ovrMGreenRegTrueCount );
System.out.println("Fairways hit: " + ovrMFairwaysTrueCount);
System.out.println("Putts taken: " + OvrMPutts);
} else if (course == 1){
int CCoursePar = 72;
int[] CScore = new int [18];
boolean[] CGR = new boolean[18];
boolean[] CFH= new boolean[18];
int[] CPutts = new int[18];
int ovrCFairwaysTrueCount = 0;
int ovrCGreenRegTrueCount = 0;
int CRawScore = 0;
int OvrCPutts = 0;
for (int i = 0; i <= 17; i++){
//take data in arrays using i to create variables
int j = i+1;
System.out.println("Enter your score for hole " + j + ": ");
CScore[i] = scan.nextInt();
System.out.println("Green in Regulation? (type true or false) ");
CGR[i] = scan.nextBoolean();
System.out.println("Fairway hit? (type true or false)");
CFH[i] = scan.nextBoolean();
System.out.println("How many putts did you take?");
CPutts[i] = scan.nextInt();
//calculate totals
//boolean counter for total greens hit in regulation
boolean[] OvrCGreenReg = { CGR[i]};

for (boolean b : OvrCGreenReg){
if (b) {
ovrCGreenRegTrueCount++;
}
}
boolean[] OvrCFairways = {CFH[i]};
for (boolean b: OvrCFairways){
if (b) {
ovrCFairwaysTrueCount++;
}
}
CRawScore += CScore[i];
OvrCPutts += CPutts[i];
}
int CAdjustedScore = CRawScore - CCoursePar;

// print stats
System.out.println("Here is your Calloway Gardens Round Overview!");
System.out.println("----------------------------------------");
System.out.println("Raw score: " + CRawScore);
if ( CAdjustedScore > 0){
System.out.println("Adjusted score: +" + CAdjustedScore);
} else if ( CAdjustedScore <= 0){
System.out.println("Adjusted score: " + CAdjustedScore);
}
System.out.println("Greens hit in regulation: " + ovrCGreenRegTrueCount );
System.out.println("Fairways hit: " + ovrCFairwaysTrueCount);
System.out.println("Putts taken: " + OvrCPutts);
}
// calculate raw score
}else if ( function .equals("RoundAnalyzation")){
Object[] ratebases = {"Rate off my averages", "Rate off average golfer"};
int ratebase = JOptionPane.showOptionDialog(
null,
"What should your round be rated on?",
"Base",

JOptionPane.YES_NO_CANCEL_OPTION, // defines what kind of options there are
JOptionPane.QUESTION_MESSAGE,
null, // no special icon
ratebases, //what each button is i.e seperate course
ratebases[0] // default selected option
);
// Enter Round stats
System.out.println("Lets take your round stats");
System.out.println("--------------------------------");
System.out.println("Enter your raw score: (As a double)");
double PRRawScore = scan.nextDouble();
System.out.println("Enter your # of greens hit in regulation: (As a double)");
double PRGHR = scan.nextDouble();
System.out.println("Enter your # of fairways hit off the tee: (As a double)");
double PRFWH = scan.nextDouble();
System.out.println("Enter your # of putts: (As a double)");
double PRPutts = scan.nextDouble();
if( ratebase == 0){
//take averages
System.out.println("Now, let's take your average stats!");
System.out.println("-------------------------------");
System.out.println("Enter your average raw score: (As a double)");
double PAvgRawScore = scan.nextDouble();
System.out.println("Enter your average # of greens hit in or under regulation per round:
(As a double)");
double PAvgGHR = scan.nextDouble();
System.out.println("Enter your average # of fairways hit off the tee per round: (As a
double)");
double PAvgFWH = scan.nextDouble();
System.out.println("Enter your average # of putts per round: (As a double)");
double PAvgPutts = scan.nextDouble();
//make calculations
double RSW = ((((PAvgRawScore - PRRawScore)/PAvgRawScore)*100)*.35);
double GHW = ((((PRGHR - PAvgGHR)/ PAvgGHR)*100)*.35);
double FWW = ((((PRFWH - PAvgFWH)/ PAvgFWH)*100)*.30);
double OvrRA = RSW + GHW + FWW;
double RoundedOvrRA = Math.round(OvrRA *100.0)/100.0;

if (RoundedOvrRA > 20){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("A rank round! Way better than your average round!");
if( PRPutts > PAvgPutts){
System.out.println("You putted " + (PRPutts - PAvgPutts) + " more times than usual,
work on your putting.");
} else{
System.out.println("You putted " + (PAvgPutts - PRPutts) + " less times than usual,

work on your irons and driver.");
}
} else if (RoundedOvrRA > 10){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("B rank round! Slightly better than your average");
if( PRPutts > PAvgPutts){
System.out.println("You putted " + (PRPutts - PAvgPutts) + " more times than usual,
work on your putting.");
} else{
System.out.println("You putted " + (PAvgPutts - PRPutts) + " less times than usual,

work on your irons and driver.");
}
} else if (RoundedOvrRA > -10){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("C rank round! This is an average round for you");
if( PRPutts > PAvgPutts){
System.out.println("You putted " + (PRPutts - PAvgPutts) + " more times than usual,
work on your putting.");
} else{
System.out.println("You putted " + (PAvgPutts - PRPutts) + " less times than usual,

work on your irons and driver.");
}
} else if( RoundedOvrRA > -20){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("D rank round! This is a slightly below average round");
if( PRPutts > PAvgPutts){
System.out.println("You putted " + (PRPutts - PAvgPutts) + " more times than usual,
work on your putting.");
} else{

System.out.println("You putted " + (PAvgPutts - PRPutts) + " less times than usual,

work on your irons and driver.");
}
}else{
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("F rank round! This was well below your average round");
if( PRPutts > PAvgPutts){
System.out.println("You putted " + (PRPutts - PAvgPutts) + " more times than usual,
work on your putting.");
} else{
System.out.println("You putted " + (PAvgPutts - PRPutts) + " less times than usual,

work on your irons and driver.");
}
}

}else if(ratebase == 1){
double RSW = AGRSWC(PRRawScore);
double GHW = ((((PRGHR - 7)/ 7)*100)*.35);
double FWW = ((((PRFWH - 9)/ 9)*100)*.30);
double OvrRA = RSW + GHW + FWW;
double RoundedOvrRA = Math.round(OvrRA *100.0)/100.0;
if (RoundedOvrRA > 20){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("A rank round! Way better than the average round!");
if( PRPutts > 37){
System.out.println("You putted " + (PRPutts - 37) + " more times than the average
golfer, work on your putting.");
} else{
System.out.println("You putted " + (37 - PRPutts) + " less times than the average

golfer, work on your irons and driver.");
}
} else if (RoundedOvrRA > 10){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("B rank round! Slightly better than average round");
if( PRPutts > 37){
System.out.println("You putted " + (PRPutts - 37) + " more times than usual, work on
your putting.");

} else{
System.out.println("You putted " + (37 - PRPutts) + " less times than the average

golfer, work on your irons and driver.");
}
} else if (RoundedOvrRA > -10){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("C rank round! This is an average round for for an amatuer golfer");
if( PRPutts > 37){
System.out.println("You putted " + (PRPutts - 37) + " more times than usual, work on
your putting.");
} else{
System.out.println("You putted " + (37 - PRPutts) + " less times than the average

golfer, work on your irons and driver.");
}
} else if( RoundedOvrRA > -20){
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("D rank round! This is a slightly below average round");
if( PRPutts > 37){
System.out.println("You putted " + (PRPutts - 37) + " more times than usual, work on
your putting.");
} else{
System.out.println("You putted " + (37 - PRPutts) + " less times than the average

golfer, work on your irons and driver.");
}
}else{
System.out.println("Your Round Rating: " + RoundedOvrRA);
System.out.println("-----------------------------------");
System.out.println("F rank round! This was well below the average round");
if( PRPutts > 37){
System.out.println("You putted " + (PRPutts - 37) + " more times than usual, work on
your putting.");
} else{
System.out.println("You putted " + (37 - PRPutts) + " less times than the average

golfer, work on your irons and driver.");
}
}
}
}else{
System.out.println("Invalid function entered, please rerun and check caps.");

}
} public static double AGRSWC(double num1){
num1 = ((((94 - num1)/94)*100)*.35);
return num1;
}
}

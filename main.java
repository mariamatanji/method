import java.util.Scanner;
public class HeightPrinter {
  public static void printFeetInchShort(int numFeet, double numInches){
    System.out.println(nymFeet + "'" + numInches + "\"");
  }
  public static void main(String[] args){

    Scanner scnr = new Scanner(System.in);
    int userFeet;
    double iserInches;
    userFeet = scnr.nextInt();
    userInches = scnr.nextDouble();
    printFeetInchShort(userFeet, userInches);
    
  }
}

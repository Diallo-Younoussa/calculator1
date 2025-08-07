import java.util.Scanner;
public class Calculator {
    public static void main (String[]args){



Scanner scanner= new Scanner(System.in);
double Principal;
double rate;
int timesCoumpouded;
int Years;
double amount;
   System.out.println("==================================");
System.out.println("----- WELCOME TO YOUNG CODE ------");
System.out.println("==================================");

System.out.print("enter the principal: ");
Principal = scanner.nextInt();

System.out.print("enter the rate: ");
rate = scanner.nextDouble()/100;

System.out.print("enter the # of timesCoumpouded:  ");
timesCoumpouded = scanner.nextInt();

System.out.print("enter the # of years: ");
Years = scanner.nextInt();

amount= Principal * Math.pow(1 + rate / timesCoumpouded, timesCoumpouded * Years);

System.out.printf("the amount after %d years is $%.2f\n",Years,amount);

  System.out.println("==================================");
System.out.println("----- Thank you ------");
System.out.println("==================================");

scanner.close();
    }
}
/*import java.util.Scanner;

public class  {
      public static void printBanner(String message) {
        String border = "=".repeat(message.length() + 8);
        System.out.println(border);
        System.out.println("=== " + message.toUpperCase() + " ===");
        System.out.println(border);
    }
    public static void main (String[]args){

printBanner(" BEAST MODE ACTIVATED 🚀 I AM A CODE WARRIOR ");


Scanner scanner = new Scanner(System.in);


System.out.print(" ");
 = scanner.next().toUpperCase();


scanner.close();

    
printBanner("PEACE AND LOVE >>> Created by: [ YOUNG CODE ] >>> ");
 System.out.println("***** LEARN. CODE. REPEAT.**********  ");   
    }
} */
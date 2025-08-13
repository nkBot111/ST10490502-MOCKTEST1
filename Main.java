import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

    //Declare and initialise the arrays
        String months[] = {"JAN", "FEB", "MAR"};
        String speed[][] = {
                {"128km", "135km", "139km"},
                {"155km", "129km", "175km"},
                {"129km", "130km", "185km"},
                {"195km", "155km", "221km"}
        };
        String cities [] = {"JHB", "DBN", "CTN", "PE"};

        System.out.println();

    //Print header for the report
        System.out.println("***********************************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("***********************************************************");

        System.out.println();

    //For loop
        for (int i = 0; i < months.length; i++) {
            System.out.println("i =" + months.length);
        }

        for (int j = 0; j < speed.length; j++) {
            System.out.println("j =" + speed.length);
        }

        for (int m = 0; m < cities.length; m++) {
            System.out.println(" m =" + cities.length);
        }

    //Print header for statistics
        System.out.println("*********************************************************");
        System.out.println("SPEEDING FINES STATISTICS");
        System.out.println("*********************************************************");


    //Determining the maximum and minimum speed


    //Printing and displaying the maximum and minimum speed captured
        System.out.println("Maximum speed captured: ");
        System.out.println("Minimum speed captured: ");
        System.out.println("***********************************************");

    }
}
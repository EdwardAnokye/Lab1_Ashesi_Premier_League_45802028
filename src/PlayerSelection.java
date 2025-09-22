//Author: Edward Anokye
//Date: 19/09/25
//Program: Ashesi Premier League

import javax.swing.*;
import java.util.Scanner;


public class PlayerSelection {
    public static void main(String[] args) {
        // Name
        Scanner input = new Scanner(System.in);
        System.out.println("Enter player name: ");
        String footballPlayer = input.next();
        System.out.println("Player:" + footballPlayer);

        //Age+Category
        System.out.print("Enter player age : ");
        byte age = input.nextByte();
        System.out.println("Age:" + age);

//        age++;
//        System.out.println("Age in years:" + age);

        //Category
        String category;
        if (age < 20)
            category = "Rising Star";

        else if (age >= 20 && age <= 30)
            category = "Prime Player";
        else
            category = "Veteran";

        System.out.println("Category: " + category);

        //Height
        System.out.print("Enter player height (in meters):");
        double height = input.nextDouble();
        final byte METER = 100;
        double convertedHeight = height * METER;
        int roundedHeight = (int) convertedHeight;
        System.out.println("Height:" + roundedHeight);

        //Height
        System.out.print("Enter player weight (in lbs): ");
        double weight = input.nextDouble();
        final double POUND = 0.45359327;
        double convertedWeight = weight * POUND;
        int roundedWeight = (int) convertedWeight;
        System.out.println("Weight:" + roundedWeight);

        //Jersey
        System.out.print("Enter jersey number;");
        byte jerseyNumber = input.nextByte();

        //jerseyNumber--;
        //System.out.println("You concede a penalty!:" + jerseyNumber);


        //Position
        System.out.println("Enter Jersey number again for position:");
        byte jerseyNumber2 = input.nextByte();
//
        switch (jerseyNumber2) {
            case 1 -> System.out.println("Goalkeeper");
            case 2, 5 -> System.out.println("defender");

            case 6, 8 -> System.out.println("midfielder");

            case 7, 11 -> System.out.println("Winger");

            case 9 -> System.out.println("Striker");

            case 10 -> System.out.println("Playmaker");

            default -> System.out.println("Player position not known");
        }

        // Attacker Jersey
        String attackerJersey;
        if (jerseyNumber == 7 || jerseyNumber == 9 || jerseyNumber == 11)
            attackerJersey = "Yes";
        else
            attackerJersey = "No";
        System.out.println("Attacker jersey:" + attackerJersey);

        //Eligibility
        String matchEligibility;
        if ((18 <= age && 35 >= age) && ( 90 >= roundedWeight ))
            matchEligibility = "Eligible";
        else
            matchEligibility = " Not Eligible" ;

        System.out.println("Match eligibility:" + matchEligibility);

        //Lineup Decision
        String lineupDecision = "Ready for a decision...";
        if ("Prime Player" == category){
            if (convertedWeight < 80)
                lineupDecision = "You're on the lineup";


        } else if ("Veteran" == category){
            lineupDecision = "You're  not on the lineup";}
        else if ("Rising Star" == category){
            lineupDecision ="You're  not on the lineup";}

        else
            System.out.println("Wrong weight to start, you are on the bench");




        //Final Decision
        String eligible = (age > 18 && convertedWeight <= 90 && age < 35) ? "Play" : "Rest";
        System.out.println("Status: " + eligible);

        //Unwanted fallthrough

        System.out.println("Enter Jersey number again for position:");
        byte jerseyNumber3  = input.nextByte() ;


        switch (jerseyNumber3) {
            case 1:
                System.out.println("Goalkeeper");
                break;
            case 2:
                System.out.println("defender");

            case 5:
                System.out.println("defender");
                break;

            case 6:
                System.out.println("midfielder");

            case 7:
                System.out.println("Winger");

            case 8:
                System.out.println("midfielder");
                break;

            case 9:
                System.out.println("Striker");
                break;
            case 11:
                System.out.println("Winger");
                break;

            case 10:
                System.out.println("Playmaker");
                break;
            default:
                System.out.println("Player position not known");}


        System.out.println("Player:" + footballPlayer);
        System.out.println("Age:" + age+ " "+ category);
        System.out.println("Weight:" + roundedWeight+"kg");
        System.out.println("Height:" + roundedHeight+"cm");
        System.out.println("Jersey:" + jerseyNumber2);
        System.out.println("Attacker jersey:" + attackerJersey);
        System.out.println("Eligibility:"+ matchEligibility);
        System.out.println("Lineup Decision:"+ lineupDecision );
        System.out.println("Final Decision: " + eligible);





        input.close();

    }

}














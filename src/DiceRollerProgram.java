import java.util.Random;
import java.util.Scanner;

public class DiceRollerProgram {
    public static void main(String[] args) {

        Scanner scanner  = new Scanner(System.in);
        Random random = new Random();
        int numOfDice;
        int total=0;

        System.out.print("Enter the # of dice to roll: ");
        numOfDice = scanner.nextInt();

        if(numOfDice >0){
            for (int i = 1; i <= numOfDice; i++) {
                int roll = random.nextInt(6)+1;
                printDice(roll);
                System.out.println("You rolled " + roll);
                total += roll;
            }
            System.out.println("Total: " + total);

        }else{
            System.out.println("# of dice can't be negative");
        }

    }
    static void printDice(int num){
        String dice1 =
                " _______\n" +
                        "|       |\n" +
                        "|   •   |\n" +
                        "|       |\n" +
                        " -------\n";

        String dice2 =
                " _______\n" +
                        "| •     |\n" +
                        "|       |\n" +
                        "|     • |\n" +
                        " -------\n";

        String dice3 =
                " _______\n" +
                        "| •     |\n" +
                        "|   •   |\n" +
                        "|     • |\n" +
                        " -------\n";

        String dice4 =
                " _______\n" +
                        "| •   • |\n" +
                        "|       |\n" +
                        "| •   • |\n" +
                        " -------\n";

        String dice5 =
                " _______\n" +
                        "| •   • |\n" +
                        "|   •   |\n" +
                        "| •   • |\n" +
                        " -------\n";

        String dice6 =
                " _______\n" +
                        "| •   • |\n" +
                        "| •   • |\n" +
                        "| •   • |\n" +
                        " -------\n";
        switch (num){
            case 1:
                System.out.println(dice1);
                break;
            case 2:
                System.out.println(dice2);
                break;
            case 3:
                System.out.println(dice3);
                break;
            case 4:
                System.out.println(dice4);
                break;
            case 5:
                System.out.println(dice5);
                break;
            case 6:
                System.out.println(dice6);
                break;
            default :
                System.out.println("Invalid Input");
        }
    }
}
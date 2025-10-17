import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner input = new Scanner(System.in);
        boolean done = false;
        boolean gameOver = false;
        boolean pointDone = false;
        String yesOrNo = "";
            System.out.println("Welcome to Craps! Please type Y to start the game.");
            yesOrNo = input.nextLine();
            do {
            if (yesOrNo.equals("Y")) {
                int roll1 = rand.nextInt(6) + 1;
                int roll2 = rand.nextInt(6) + 1;
                int sum = roll1 + roll2;
                System.out.println("You rolled " + roll1 + " and " + roll2);
                System.out.println("The sum of both rolls is: " + sum);
                do {
                        if (sum == 2 || sum == 3 || sum == 12) {
                        System.out.println("You rolled " + sum + ". You crapped out! Womp womp!");
                        done = true;
                        }
                        if (sum == 7 || sum == 11) {
                        System.out.println("You rolled " + sum + ". You rolled a natural! You win!");
                        done = true;
                        }
                        if (sum == 4 || sum == 5 || sum == 6 || sum == 8 || sum == 9 || sum == 10) {
                        System.out.println("You rolled " + sum + ". You rolled the point. Now you must roll until you match that number, but don't roll a 7 or you lose! Press Y to roll again.");
                        do {
                            Scanner pointCheck = new Scanner(System.in);
                            yesOrNo = pointCheck.nextLine();
                            if (yesOrNo.equals("Y")) {
                                int pointRoll = rand.nextInt(6) + 1;
                                int pointRoll2 = rand.nextInt(6) + 1;
                                int pointSum = pointRoll + pointRoll2;
                                System.out.println("You rolled " + pointRoll + " and " + pointRoll2);
                                System.out.println("The sum of both rolls is: " + pointSum);
                                if (pointSum == 7) {
                                    System.out.println("You crapped out! womp womp!");
                                    pointDone = true;
                                    done = true;
                                }
                                if (pointSum == sum) {
                                    System.out.println("You rolled the point sum, you win!");
                                    pointDone = true;
                                    done = true;
                                }
                                if (pointSum != 7 && pointSum != sum) {
                                    System.out.println("You rolled " + pointSum + ". You need to roll " + sum + " to win. Press Y to roll again.");
                                }
                            }
                        } while (!pointDone);
                    }
                }while (!done);
            }System.out.println("Would you like to play again? (Y/N)");
            yesOrNo = input.nextLine();
            if (yesOrNo.equals("N")) {
                gameOver =  true;
            }
        }while (!gameOver) ;
    }
}

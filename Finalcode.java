/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finalcode;
import java.util.Scanner;
/**
 *
 * @author kahme
 */
public class Finalcode {

    /////////////////////////////////////////////////////"Dice functionality"///////////////////////////////////////////////////////////////////
    public static int dicerolling() {
        //1st dice roll numbers from 1-6
        int dice1 = (int) (Math.random() * 6) + 1;
        //2nd dice roll numbers from 1-6
        int dice2 = (int) (Math.random() * 6) + 1;
        //Showing both dice values to the player then the total from these 2.
        System.out.println("You got" + " " + dice1 + " " + "AND" + " " + dice2);
        System.out.println("Which is:" + " " + (dice1 + dice2));
        // returning the total value for further rounds in the game.
        return dice1 + dice2;
    }

    //////////////////////////////////////////////////////"Choosing a column"//////////////////////////////////////////////////////////////////
    public static int columnchoice(Scanner input, int player, int[] playercolumns) {
        //Variable to store chosen column number
        int column = 0;
        // check to see if column choice is valid
        boolean valid = false;
        //Loop will keep asking to choose a column until the player picks a correct and available column
        while (!valid) {
            System.out.println("\nNow, choose a column from 2 till 12 where you like to place your score.");
            //inputting the column number
            column = input.nextInt();
            //prevents input from skipping for next player
            input.nextLine();
            //convert column number (2–12) into array index so that when count start from 0 in array,
            //the column number instead of being 0, it will be 2 because columns range from number 2 till 12.
            int index = column - 2;
            //If/Else statement if the correct column number is choosed.
            if (column < 2 || column > 12) {
                System.out.println("Out of Range! Please choose a column from 2 till 12!");
            // if the choosen column is already occupied.
            } else if (playercolumns[index] != 0) {
                System.out.println("This position is already occupied! Please choose another one.");
            // if choice is valid, exit the group.
            } else {
                valid = true;
            }
        }
        // Return for further functionality in the future rounds.
        return column;
    }

    //////////////////////////////////////////////"Updating the column according to their score"/////////////////////////////////////////////////
    public static void columnupdate(int column, int player, int score,
            int[] p1, int[] p2, int[] p3) {

        // Converting column number (2–12) to array index
        int index = column - 2;
        // Depending on which player it is, update their respective array
        if (player == 1)
            p1[index] = score;
        if (player == 2)
            p2[index] = score;
        if (player == 3)
            p3[index] = score;
    }

    ////////////////////////////////////////////////////////"Score Table"///////////////////////////////////////////////////////////////////////
    public static void table(int[] p1, int[] p2, int[] p3) {
        // Print the header for the table
        System.out.println("\nTable score:");
        // Print the column numbers from 2 to 12
        System.out.print("\nColumns: ");
        for (int c = 2; c <= 12; c++) {
            // Keeps all columns in one line
            System.out.print(c + "   ");
        }
        System.out.println();

        // Displaying all 3 players' rows of scores
        // This is for player 1
        System.out.print("     " + "P1: ");
        // Getting each column value
        for (int i = 0; i < p1.length; i++) {
            int value = p1[i];
            //if no score, stays empty
            if (value == 0)
                System.out.print(".   ");
            else if (value < 10)
                System.out.print(value + "   ");// single-digit
            else
                System.out.print(value + "  ");// double-digits
        //Just to make sure the alignment of the table doesnt change when double digits are printed
        }
        System.out.println();
        // This is for player 2
        System.out.print("     " + "P2: ");
        for (int i = 0; i < p2.length; i++) {
            int value = p2[i];
            if (value == 0)
                System.out.print(".   ");
            else if (value < 10)
                System.out.print(value + "   ");
            else
                System.out.print(value + "  ");
        }
        System.out.println();
        // This is for player 3
        System.out.print("     " + "P3: ");
        for (int i = 0; i < p3.length; i++) {
            int value = p3[i];
            if (value == 0)
                System.out.print(".   ");
            else if (value < 10)
                System.out.print(value + "   ");
            else
                System.out.print(value + "  ");
        }
        System.out.println();

    }

 /////////////////////////////////////////////"Checking the winner of the column"./////////////////////////////////////////////////////////////
    public static void columnboolean(int column, int[] p1, int[] p2, int[] p3,
            int[] points, boolean[] complete) {

        // Converting column number (2–12) to array index
        int index = column - 2;
         // Check if all 3 players have filled this column and if it’s not already completed
        if (p1[index] != 0 && p2[index] != 0 && p3[index] != 0 && !complete[index]) {
            // Get scores from that column for all 3 players
            int v1 = p1[index];
            int v2 = p2[index];
            int v3 = p3[index];
            // Assume player 1’s score is highest first
            int max = v1;
            int winner = 1;

            // Check if player 2 has a higher score
            if (v2 > max) {
                max = v2;
                winner = 2;
            }
            // Check if player 3 has a higher score
            if (v3 > max) {
                max = v3;
                winner = 3;
            }

            // Count how many players have the maximum score? meaning the same score.
            int countmax = 0;

            if (v1 == max)
                countmax++;
            if (v2 == max)
                countmax++;
            if (v3 == max)
                countmax++;
            // If only player one has the max score, he/she win the column
            if (winner == 1) {
                points[0] = points[0] + column;
                System.out.println("Column" + " " + column + " completed! Player 1 wins this column!");
            // If only player two has the max score, he/she win the column
            } else if (winner == 2) {
                points[1] = points[1] + column;
                System.out.println("Column" + " " + column + " completed! Player 2 wins this column!");
            // If only player three has the max score, he/she win the column
            } else if (winner == 3) {
                points[2] = points[2] + column;
                System.out.println("Column" + " " + column + " completed! Player 3 wins this column!");
            // If more than one player has the max score, it's a tie
            } else {
                System.out.println("Column" + " " + column + " is a tie!!!");
            }
            // Mark this column as completed
            complete[index] = true;
        }

    }

   ///////////////////////////////////////////////////"Players total score"///////////////////////////////////////////////////////////////////////////
    public static void totalscore(int[] points, boolean End) {
        //Message display when the game is over.
        if (End) {
            System.out.println("\nFinal Scores:");
        //Message display after each round during the game.
        } else {
            System.out.println("\nLatest Score:");
        }
        // Print total points for each player
        System.out.println("   Player 1 :" + points[0]);
        System.out.println("   Player 2 :" + points[1]);
        System.out.println("   Player 3 :" + points[2]);
    }

 /////////////////////////////////////////////////////////"Main Game"////////////////////////////////////////////////////////////////////////////////
    public static void main(String[] args) {
        // Create a Scanner to take input from user
        Scanner input = new Scanner(System.in);
         // Number of columns and rounds (both are 11).
         //Used a different name for columns to prevent syntax error.
        int Pillars = 11;
        int Roundss = 11;
        //arrays for players score in column
        //array for points for storing only 3 players score limiting the length to 3.
        //last is the boolean array to check if column is complete
        int[] p1 = new int[Pillars];
        int[] p2 = new int[Pillars];
        int[] p3 = new int[Pillars];
        int[] points = new int[3];
        boolean[] complete = new boolean[Pillars];

        //Intro of the game
        System.out.println("Welcome to Column Wars!!");
        System.out.println("\n-Roll the dice to get a score, then place it in any of the following 11 columns.");
        System.out.println("-Player with the highest score in the column, wins the column.");
        System.out.println("-Then, the player with the most amount of columns wins the entire game!!");
        System.out.println("\nPress ENTER to start the game.");
        //extra feature by commanding user t press enter to start the game.
        input.nextLine();
        
        //For loop which runs for each round till 11th round
        for (int round = 1; round <= Roundss; round++) {
            System.out.println("\nRound " + round);
        // For loop for the players game functionality after each round taking turns.
            for (int player = 1; player <= 3; player++) {
                System.out.println("\nPlayer " + player + ", press ENTER to roll your both dices");
                input.nextLine();

                //calling the method dicerolling
                //roll the dice and get the total
                int total = dicerolling();
                int column = 0;
                
                // Player chooses which column to place the total in
                if (player == 1) {
                    column = columnchoice(input, player, p1);

                } else if (player == 2) {
                    column = columnchoice(input, player, p2);
                } else {
                    column = columnchoice(input, player, p3);
                }
                //calling the methods columnupdate and columnboolean
                // Update the table with player’s score and check winner
                columnupdate(column, player, total, p1, p2, p3);
                columnboolean(column, p1, p2, p3, points, complete);

            }
            //lastly,calling the methods totalscore and table.
            // Show scores and table after every round
            totalscore(points, false);
            table(p1, p2, p3);
        }

        // When game ends, print final results
        System.out.println("\nGAME OVER!!");
        totalscore(points, true);

        // Store final scores for comparison
        int p1total = points[0];
        int p2total = points[1];
        int p3total = points[2];

        //Finding out which player has the highest score?
        //which ever player gets the highest declared winner
        //or else, it will a tie if 2 or 3 players go the same score.
        if (p1total > p2total && p1total > p3total) {
            System.out.println("\nPlayer 1 is the Winner!!!!");
        } else if (p2total > p1total && p2total > p3total) {
            System.out.println("\nPlayer 2 is the Winner!!!!");
        } else if (p3total > p1total && p3total > p2total) {
            System.out.println("\nPlayer 3 is the Winner!!!!");
        } else {
            System.out.println("Its a tie!!! Good game you three!!!");
        }
    }////////////////////////////////////////////////////////////The END///////////////////////////////////////////////////////////////////////
}
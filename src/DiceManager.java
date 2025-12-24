//Levi Metzger
//Dice Roller
import java.util.Scanner;
import java.util.Arrays;

public class DiceManager {
        final int ROLLS = 1000;
        final int DICE = 2;
        final int SIDES = 6;

        Scanner scnr;
        DiceFactory diceRoller;

        public DiceManager()
        {
            diceRoller = new DiceFactory();
            scnr = new Scanner(System.in);
        }

        /**
         * Launch the Dice Roller program menu.
         */
        public void go()
        {
            System.out.println("\nWelcome to Dice Roller.\n");
            boolean quit = false;

        	while(!quit){
                displayMenu();

                switch(inputInt(scnr, "Enter your choice: ", 0, 3)){
                    case 0:
                        quit = true;
                        break;
                    case 1:
                        diceRoller.rollDice(ROLLS, SIDES, DICE);
                        System.out.println(diceRoller.getResults());
                        break;
                    case 2:
                        int numRolls, numSides, numDice;
                        //parameters set so that the highest possible roll result is 1000
                        numDice = inputInt(scnr, "Enter the desired number of dice: ", 1, 1000 / 3);
                        numSides = inputInt(scnr, "Enter the desired number of sides on each die: ", 3, 1000 / numDice);
                        numRolls = inputInt(scnr, "Enter the desired number of rolls: ", 1, Integer.MAX_VALUE);
                        diceRoller.rollDice(numRolls, numSides, numDice);
                        System.out.println(diceRoller.getResults());
                        break;
                    case 3:
                        System.out.println("Results array: " + Arrays.toString(diceRoller.getArray()));
                        break;
                    default:
                        System.out.println("Error");
                }
            }
         }

        /**
         * Private helper method that displays the menu.
         */
        private void displayMenu()
        {
            System.out.println("\nHere's the menu of choices -");
            System.out.println("0) Quit");
            System.out.printf("1) Quick roll with the default values (rolls = %d, dice = %d, sides = %d)\n", ROLLS, DICE, SIDES);
            System.out.println("2) Custom dice rolling (You enter the number of rolls, dice and sides.)");
            System.out.println("3) Get the array showing the results of the last simulation.");
        }

        /**
         * (Mostly) Error-proof method to get an int in a specified range from the user.
         * This method would be best as a static method in some library so that it can be used
         * in any of our programs.  That's why the first parameter is a Scanner object.
         * @param input - the Scanner object previously created for input.
         * @param prompt - the message to be displayed for the input prompt.
         * @param min - the smallest number allowed.
         * @param max - the largest number allowed.
         * @return the int entered by the user.
         */
        private int inputInt(Scanner input, String prompt, int min, int max)
        {
            int number = -1;    // -1 Just to make the compiler happy.
            boolean wrong = true;
            do
            {
                try
                {
                    System.out.print(prompt);
                    number = Integer.parseInt(input.nextLine());

                    if (number > max || number < min)
                    {
                        System.out.printf("That number is out of range [%d to %d].  Try again.\n",
                                min, max);
                    }
                    else    // good input
                    {
                        wrong = false;
                    }
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Make sure you enter an integer.  Try again.");
                }
            } while (wrong);

            return number;
        }
    }




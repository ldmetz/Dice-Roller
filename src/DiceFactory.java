//Levi Metzger
//Dice Roller
import java.util.Random;

public class DiceFactory {

    private int myNumberOfDice, myNumberOfRolls, myNumberOfSides;
    private int[] results;
	
	/**
	 * The rollDice method simulates rolling numberOfDice with numberOfSides the numberOfRolls times.
	 * The method doesn't return anything.
	 * @param int numberOfRolls - the number of times the dice are to be rolled.
	 * @param int numberOfSides - the number of sides for each die.
	 * @param int numberOfDice - the number of dice to be rolled.
	 */
	public void rollDice(int numRolls, int numSides, int numDice){
		myNumberOfDice = numDice;
		myNumberOfRolls = numRolls;
		myNumberOfSides = numSides;
		results = new int[numSides * numDice - (numDice - 1)];
		int rollValue = 0;
		Random randGen = new Random();

		for(int i = 0; i < numRolls; i++){
			rollValue = 0;
			for(int j = 0; j < numDice; j++){
				rollValue += randGen.nextInt(numSides);
			}
			results[rollValue]++;
		}
	}
    
	/**
	 * The getResults method builds a String showing the results of the last simulation.
	 * @return - the String containing the results of the simulation.
	 */
	public String getResults(){
		String resultString = "\n";
		//width set by calculating the number of digits in the largest value, plus 4
		String formatString = "%-" + ((int)Math.log10(myNumberOfDice * myNumberOfSides) + 4) + "s%,d\n";
		if(results == null){
			resultString = "";
		}
		else{
			for(int i = 0; i < results.length; i++){
				resultString = resultString.concat(String.format(formatString, (i + myNumberOfDice) + ")", results[i]));
			}
		}
		return resultString;
	}
	
	/**
	 * Return an int array with the results of the last simulation.
	 * @return int array with the results of the last simulation.
	 */
	public int[] getArray(){
        if(results == null){
            return null;
        }
		int[] arrayClone = results.clone();
		return arrayClone;
	}
}


package ph.com.bpi.activity;
import java.util.Scanner;


/**
 * 
 */
public class Act2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		// Create a Scanner object
		Scanner input = new Scanner(System.in);
		
		// Read user input
		System.out.print("Enter your age: ");
		String Inputage = input.nextLine();
		
	
		int ageInt = Integer.parseInt(Inputage);
		double ageDouble = Double.parseDouble(Inputage);
		
		//Display output 
		System.out.println("Your age in int: " + ageInt);
		System.out.println("Your age in double: " + ageDouble);
		
	
		
	}

}

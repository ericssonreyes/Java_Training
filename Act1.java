
package ph.com.bpi.activity;
import java.util.Scanner;


/**
 * 
 */
public class Act1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		
		Scanner input = new Scanner(System.in);
		
	
		System.out.print("What's your name? ");
		String Inputname = input.nextLine();
		
		
		System.out.print("Hello, " + Inputname + "!" );
	}

}
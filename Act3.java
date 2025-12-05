package ph.com.bpi.activity;
import java.util.Scanner;


/**
 * 
 */
public class Act3 {

	/**
	 * @param args
	 */
	
	public static int Sum(int x,int y) {
		int sum = x + y;
		return sum;
	}
	
	public static int Product(int x,int y) {
		int product = x * y;
		return product;
	}
	
	public static int Difference(int x,int y) {
		int Difference = x - y;
		return Difference;
	}
	
	public static void main(String[] args) {
		
		
			Scanner input = new Scanner(System.in);
				
		
			System.out.print("Enter first number: ");
			String Inpnum1 = input.nextLine();
		
			System.out.print("Enter second number: ");
			String Inpnum2 = input.nextLine();

		int num1 = Integer.parseInt(Inpnum1);
		int num2 = Integer.parseInt(Inpnum2);

		//Display result 
		System.out.println("Sum : "+ Sum(num1,num2));
		System.out.println("Product : " + Product(num1,num2));
		System.out.println("Difference : " + Difference(num1,num2));
	}

}

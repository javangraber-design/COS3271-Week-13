//Programmer: Javan Graber
//Date: 12/1/26
//Title: Text Processing APP

//Note: I received assistance from my brother in this code on how to link methods of separate files together.
//I also received assistance in debugging a console print of an identification number for separate files.


package javanproject;
import java.util.Scanner;

//Create the main class containing the mainline
public class MyProject {   
    static Scanner userinput = new Scanner(System.in); 
    
    //Create the functions
	static void displayApp() {
		Display displayMethod = new Display();
		displayMethod.CreateDisplayApp();
		}
	static void textArtApp() {
		Art artMethod = new Art();
		artMethod.CreateTextArtApp();
		}
	static void encouragementApp() {
		Encouragement encouragementMethod = new Encouragement();
		encouragementMethod.CreateEncouragementApp();
		}
	static void oppishApp() {
		Oppish oppishMethod = new Oppish();
		oppishMethod.CreateOppishApp();
		}
	static void calculatorApp() {
		//This method will contain the code for the encouragement APP
		}
	static void binaryCalculatorApp() {
		//This method will contain the code for the encouragement APP
		}
	static void diceApp() {
		//This method will contain the code for the dice APP
		}
	static void fibonacciApp() {
		//This method will contain the code for the Fibonacci APP
		}
	static void doubleFactorialApp() {
		//This method will contain the code for the double factorial APP
		}
	
	//Create the mainline
	public static void main (String[] args){
		
		//Initialize the choice
		int choice = 10;
		
		//Go until the user enters 0
		while (choice != 0) {
			
			try {
				
				//Display the options
				System.out.println();
				System.out.println("---------Menu------------");
				System.out.println("1. Display APP");
				System.out.println("2. Text Art APP");
				System.out.println("3. Encouragement APP");
				System.out.println("4. Oppish APP");
				System.out.println("5. Calculator APP");
				System.out.println("6. Binary Calculator APP");
				System.out.println("7. Dice APP");
				System.out.println("8. Fibonacci APP");
				System.out.println("9. Double Factorial APP");
				
				System.out.println();
				System.out.println("Please enter the number for your choice (it must be an integer) or enter 0 to stop: ");
				choice = userinput.nextInt();
				userinput.nextLine();
				
				//Based on the selection, call the required function by the menu order
				if (choice == 1) {
					displayApp();
				}
				else if (choice == 2) {
					textArtApp();
				}
				else if (choice == 3) {
					encouragementApp();
				}
				else if (choice == 4) {
					oppishApp();
				}
				else if (choice == 5) {
					calculatorApp();
				}
				else if (choice == 6) {
					binaryCalculatorApp();
				}
				else if (choice == 7) {
					diceApp();
				}
				else if (choice == 8) {
					fibonacciApp();
				}
				else if (choice == 9) {
					doubleFactorialApp();
				}
				//Check for numbers beyond the specified options
				else if (choice > 9 || choice < 0) {
					System.out.println("Sorry, that integer was not a valid option!");
				}

			//Catch any exceptions for invalid input
			} catch (Exception e) {
				System.out.println("That choice was not valid. Please enter a valid integer!");
				userinput.nextLine();
			}
			
		}
	System.out.println("Thanks for using the Ultimate Computer!");
	}
		
}

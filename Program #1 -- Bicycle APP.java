//Programmer: Javan Graber
//Date: 12/1/26
//Title: Bicycle APP


package javanproject;
import java.util.Scanner;

//Create the main class containing the mainline
public class MyProject {   
    static Scanner userinput = new Scanner(System.in); 
    
	//Create the mainline
	public static void main (String[] args){
		boolean test = false;
		while (test == false) {
			try {
				//Get the variables
				System.out.println("Please enter the cadence: ");
				int newCadence = userinput.nextInt();
				userinput.nextLine();
				System.out.println("Please enter the speed: ");
				int newSpeed = userinput.nextInt();
				userinput.nextLine();
				System.out.println("Please enter the gear: ");
				int newGear = userinput.nextInt();
				userinput.nextLine();
				System.out.println("Please enter the type: ");
				String newType = userinput.nextLine();
				System.out.println("Please enter the owner: ");
				String newOwner = userinput.nextLine();
				
				//Set the test to true if the user entered everything properly
				test = true;
				
				//Create a new instance of Bicycle with an opening message
				Bicycle myBike = new Bicycle(newCadence, newSpeed, newGear, newType, newOwner);
				System.out.println();
				System.out.println("That's really cool how your bike is a " + myBike.type + ". I sure wish I had one of those!");
				System.out.println("You know what, " + myBike.owner + "? You should totally get multiple types to find which works the best for you!");
				System.out.println("Check out the menu below for some suggestions on what to do next!");
				
				//Initialize the loop that goes until the user enters 0
				int choice = 5;
				//
				while (choice != 0) {
					try {
						System.out.println();
						System.out.println();
						System.out.println("------------Menu Options-----------");
				    	System.out.println("1. Get Suggestions for Your Bicycle");
				    	System.out.println("2. Get Tips for an Exercise Plan");
				    	System.out.println("3. Display the Bicycle Information");
				    	
						System.out.println();
						System.out.println("Please enter the number for your choice (it must be an integer) or enter 0 to stop: ");
						choice = userinput.nextInt();
						userinput.nextLine();
						
						//Based on the choice, give a specific message
				    	if (choice == 1) {
				    		
				    		//Have the cadence, speed, and gear analyzed for more directed responses
							System.out.println();
							
							if (myBike.cadence >= 60) {
								System.out.println("Wow, that's really good cadence! I suggest keeping your bike well-maintained to keep that up!");
								System.out.println("Don't forget to always push yourself to reach a cadence like that! You won't regret it!");
								System.out.println();
							}
							else {
								System.out.println("Well, first I would suggest cleaning up your wheels a bit to improve the cadence.");
								System.out.println("Also, remember to really work hard. If you want to get better, always aim for a high standard.");
								System.out.println();
							}

							if (myBike.speed >= 10) {
								System.out.println("Sheesh! Your speed is pretty good! Make sure to keep your tires and wheels pumped and clean!");
								System.out.println("If you can push yourself like that, what's stopping you from even higher speeds? Go!");
								System.out.println();
							}
							else {
								System.out.println("You're not going that fast yet, but as long as you keep your wheels nice, you should be able to speed up!");
								System.out.println("Remember to focus on your growth. If you want to get better, try to periodically get to higher speeds!");
								System.out.println();
								}
							
							if (myBike.gear >= 4) {
								System.out.println("Excellent! With a gear that high, you should definitely improve your leg strength and endurance!");
								System.out.println("However, if that seems too tiring (or just to test something new), I would recommend moving down maybe one or two gears.");
								
							}
							else {
								System.out.println("Your gear is not that high yet, but I'm sure you will improve! Try out new gears and see how they feel!");
								System.out.println();
								}
						}
				    	
						else if (choice == 2) {
							
							//Have the cadence, speed, and gear analyzed for more directed responses
							if (myBike.cadence >= 60) {
								System.out.println("Wow, that's really good cadence!");
								System.out.println("If you want to exercise often, you must ensure that you consistently pursue this mark.");
								System.out.println();
							}
							else {
								System.out.println("Okay, that is not a bad starting cadence!");
								System.out.println("I would push you to aim at a higher cadence though if you want to really improve your endurance!");
								System.out.println();
							}
							
							if (myBike.speed >= 10) {
								System.out.println("Amazing! That is a great speed to start at. I would recommend consistently reaching that speed.");
								System.out.println("However, if you really want to get better, attempt stretches of even higher speeds!");
								System.out.println();
							}
							else {
								System.out.println("You're not going that fast yet, but with practice you can get higher!");
								System.out.println("Try going through stretches of road at speeds a little higher every day to improve you abilities!");
								System.out.println();
								}
							
							if (myBike.gear >= 4) {
								System.out.println("Fantastic! With a gear that high, you should definitely get stronger!");
								System.out.println("If that is not the highest, try (if you can) to be able to reach the highest by next week!");
								System.out.println("Once you can do it, I would periodically use that setting to improve your endurance.");
								System.out.println();
							}
							else {
								System.out.println("That is a good gear to start on. Try every week or so to move up one gear until you reach the highest!");
								System.out.println("Once you can do it, periodically turn the setting there to improve leg strength.");
								System.out.println();
								}
							
						}
				    	//If they want the info displayed, call the getInfo method
						else if (choice == 3) {
							System.out.println(myBike.getInfo());
						}
					//Catch any exceptions
					} catch (Exception e) {
						System.out.println("Something you entered was not valid. Make sure you enter valid information!");
						userinput.nextLine();
					}
				}
			//Catch any exceptions
			} catch (Exception e) {
				System.out.println("Something you entered was not valid. Make sure you enter valid information!");
				userinput.nextLine();
			}
		}
		
		System.out.println("Thanks for using this bicycle program!");
		
	}
		
}

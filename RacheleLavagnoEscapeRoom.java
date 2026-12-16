import java.util.Scanner;

public class RacheleLavagnoEscapeRoom {
	public static void main(String[] args)
	{
		//Create all necessary objects 
		Scanner s = new Scanner(System.in);
		CombinationLock lock = new CombinationLock("02-03-04");
		Desk desk = new Desk();
		Wardrobe wardrobe = new Wardrobe(lock);
		Door door = new Door();
		
		//Welcome Message 
		System.out.println("Welcome to ''Borrow' your sister's t-shirt!':");
		System.out.println("You are in your sister's bedroom, trying to borrow her favorite shirt.");
		System.out.println("You must find it and escape before she comes upstairs! You have 10 turn before she is coming! ");
		
		//Main Game loop
		boolean continueGame = true;
		while (continueGame)
		{
			//Prompt for a command 
			System.out.println("Please enter a command");
			String command = s.nextLine();
			
			//Process the command 
			if (command.equals("quit"))
			{
				System.out.println("You decided to give up and sneak out without the T-shirt! You lost:(");
				continueGame = false;
			}
			else if (command.equals("look"))
			{
				desk.look();
				wardrobe.look();
				door.look();
			}
			else if (command.equals("examine"))
			{
				System.out.println("Please specify what do you examine");
			}
			else if (command.equals("examine desk"))
			{
				desk.examine();
			}
			else if (command.equals("examine wardrobe"))
			{
				wardrobe.examine();
			}
			else if (command.equals("examine door"))
			{
				door.examine();
			}
			else if (command.equals("search desk"))
			{
				desk.search();
			}
			else if (command.equals("clean desk"))
			{
				System.out.println("You cleand the desk, your sister will be happy for that but did you search on it? ");
			}
			else if (command.equals("unlock wardrobe"))
			{
				wardrobe.unlock();
			}
			else if (command.equals("open wardrobe"))
			{
				wardrobe.open();
			}
			else if (command.equals("take t-shirt"))
			{
				wardrobe.takeTshirt();
			}
			else if (command.equals("listen door"))
			{
				door.listen();
			}
			else if (command.equals("exit door") || command.equals("exit room"))
			{
				door.exit(wardrobe.playerHasTshirt());
			}
			else if (command.equals("open door"))
			{
				System.out.println("The door is already open!");
			}
			else
			{
				System.out.println("Invalid command");
			}
			
			//each turn timer will decrease of 1 using method decreaseTimer
			if (!continueGame == false && !command.equals("quit") && !door.hasEscaped())
			{
				door.decreaseTimer();
			}
			
			//Before looping to the next command,
			//check to see if we have lost or won 
			if (door.getSisterDistance()<=0)
			{
				//end game (lost) 
				continueGame = false;
				System.out.println("Your sister caught you! Good luck to deal with her now! You lost:(");
			}
			else if (door.hasEscaped()) 
			{
                // end game (won)
                continueGame = false;
                System.out.println("You sneak out safely before your sister arrives. You won!");
            }
			
		} //end main loop
		
		//Goodbye 
		System.out.println("Thanks for playing");
			
				
	}

}

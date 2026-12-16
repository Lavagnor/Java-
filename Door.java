//this class represents a door
//the player must search through the desk in order to find the code. 
public class Door {
	//variables
	private int sisterDistance;
	private boolean escaped;
	
	//constructor
	public Door()
	{
		sisterDistance =10;
		escaped = false;
	}
	
	//get sisterDistance
	public int getSisterDistance()
	{
		return sisterDistance;
	}
	//get if the driver escape or not 
	public boolean hasEscaped()
	{
		return escaped;
	}
	//this will look at the door 
	public void look()
	{
		 System.out.println("You see the  door leading to the hallway."); 
    }
	//this will examine the door 
	public void examine()
	{
		System.out.println("The door you see is the one you left opened entering the room. You should be carefull and -listen door- to check if anyone is coming");
	}
	//this will listen the door 
	public void listen()
	{
		if (sisterDistance >= 6 && sisterDistance <= 10) 
		{ 
            System.out.println("You hear the TV playing downstairs. It is clear."); 
        } 
		else if (sisterDistance >= 1 && sisterDistance <= 5) 
		{ 
            System.out.println("You hear footsteps moving toward the stairs. She is coming up! You need to hurry!"); 
        }
	}
	public void exit(boolean playerHasTshirt) 
	{
        if (playerHasTshirt) 
        { 
            escaped = true;
        } 
        else 
        { 
            System.out.println("You can't leave yet! You need to find and take the t-shirt first! "
            		+ "Or you can leave without t-shirt and lose (typing quit)"); 
        }
	}
	
	//this decrease the sister's timer 
	public void decreaseTimer()
	{
		sisterDistance--;
	}
}

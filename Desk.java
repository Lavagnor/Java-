//this class represents a desk
//the player must search through the desk in order to find the code. 
public class Desk {
	//variables 
	private boolean isSearched;
	//Constructor 
	public Desk()
	{
		isSearched = false;
	}
	//this will look at the desk
	public void look()
	{
		System.out.println("You see a desk against the wall.");
	}
	//this will examine the desk 
	public void examine()
	{
		if (!isSearched)
		{
			System.out.println("The desk is covered by notebooks and papers. It is really messy!");
		}
		else
		{
			System.out.println("The desk is still a mess but you already found the sticky note with the code 02-03-04 on it");
		}
	}//end of examine()
	//this will search through the desk
	public void search()
	{
		if (!isSearched)
		{
			System.out.println("You dig through the notebooks and papers and find a sticky note with the numbers 02-03-04 written on it.");
			isSearched = true;
		}
	}
	//this will clean the desk 
	public void clean()
	{
		if (!isSearched)
		{
			System.out.println("You cleaned her desk, she will be happy! But did you pay attention in between the notebooks and papers?");
		}
		else 
		{
			System.out.println("You cleaned her desk, she will be happy! But the time is passing, you bette hurry up!");
		}
	}
	//this will kick the desk 
	public void kick()
	{
		System.out.println("You kicked the desk and a notebook almost fall down. Be carefull you shouldmbe quiet!");
	}

}

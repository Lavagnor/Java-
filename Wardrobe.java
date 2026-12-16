//This class represents the wardrobe where the t-shirt is hidden. 
//The player must unlock the combination lock, open the wardrobe and take the t-shirt. 
public class Wardrobe {
	//variables 
	private boolean isOpen;
	private boolean wardrobeHasTshirt;
	private CombinationLock lock;
	
	//constructor 
	public Wardrobe(CombinationLock lock)
	{
		this.lock = lock;
		this.isOpen =false;
		this.wardrobeHasTshirt = true;
	}
	
	
	//this will look at the wardrobe 
	public void look()
	{
		System.out.println("You see a wardrobe.");
	}
	//this will examine the wardrobe 
	public void examine()
	{
		if (!isOpen)
		{
			System.out.println("The wardrobe is closed ans secured with a combination lock. Your sister must be really annoyed by you stealing ler clothes!!");
		}
		else if (isOpen && wardrobeHasTshirt)
		{
			System.out.println("The wardrobe is open and her favorite t-shirt is hanging in front of you.");
		}
		else 
		{
			System.out.println("The wardrobe is open, but you already took the t-shirt.");
		}
	}//end of examine()
	
	//this unlock the locker  //how to add that if it already locked 
	public void unlock()
	{
		if (lock.isUnlocked()) 
		{
			System.out.println("The lock is already unlocked.");
		}
		else
		{
			boolean success = lock.unlock();
			if (success)
			{
				System.out.println("The lock pop open! The wardrobe is open now.");
			}
			else
			{
				System.out.println("The lock doesn't open. Incorrect code");
			}
		}
	}
	
	//if isUnlocked()
	//this will open the wardrobe 
	public void open()
	{
		if (lock.isUnlocked())
		{
			isOpen = true;
			System.out.println("You open the wardrobe.");
		}
		else if (isOpen)
		{
			System.out.println("The wardrobe is already open.");
		}
		else
		{
			System.out.println("The wardrobe is still locked. You cannot open it.");
		}
	}
	
	//this will take the t-shirt 
	public void takeTshirt()
	{
		if (!isOpen)
		{
			System.out.println("You cannot take the t-shirt because the wardrobe is closed.");
		}
		else if (!wardrobeHasTshirt)
		{
			System.out.println("You already have the t-shirt!");
		}
		else 
		{
			System.out.println("You grabbed the t-shirt");
			wardrobeHasTshirt = false;
		}
	}
	
	public boolean playerHasTshirt()
	{
		return !wardrobeHasTshirt;
	}

}

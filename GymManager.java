package GymManager;
// group number + names
public class GymManager 
{
	/*Instance Variables 
	 * holds the list of the members and a DEF_VALUE */
	
	private Member[] members;
	private static final int DEF_VALUE = 100;
	
	// Constructor 
	
	public GymManager()
	{
		members = new Member[DEF_VALUE];
	}
	
	// Implementation of the addMember
	public void addMember(Member member)
	{
		// Check to see if the member is null 
		if(member == null)
		{
			return;
		}
		
		// Member is added into an empty spot in the list 
		for(int i= 0; i < members.length; i++)
		{
			if(members[i] == null)
			{
				members[i] = member;
				return;
			}
		}
	}
	
	// Implementation of Remove Member | Removes members by name
	public void removeMember(String name)
	{
		// Check to see if the name is null 
		if(name == null)
		{
			return;
		}
		
		// Loop looks through the list for the name
		for(int i = 0; i < members.length; i++)
		{
			if(members[i] != null && members[i].getName().equalsIgnoreCase(name))
			{
				members[i] = null;
				return;	
			}

		}
		
		// If there is no name present then output a simple message
		System.out.println("No Member Was Found With That Name!");
	}
	
	// Implementation of Update Member
	public void updateMember(Member memberUpdate)
	{
		// Check to see if valid 
		if(memberUpdate == null)
		{
			return;
		}
		
		// update based on the updated values 
		for(int i = 0; i < members.length; i++)
		{
			if(members[i] != null && members[i].getName().equalsIgnoreCase(memberUpdate.getName()))
			{
				members[i] = memberUpdate;
				return;
			}
		}
		
		// If there is no name present then output a simple message
		System.out.println("No Member Was Found With That Name!");
	}
	
	// Implementation of getAllMembers
	public void getAllMembers()
	{
		for(Member m: members)
		{
			if(m != null)
			{
				System.out.println(m);
			}
		}
	}
	
	//Implementation of findByName()
	public void findByName(String name)
	{
		// Check to make sure the name is not null
		if(name == null)
		{
			return;
		}
		
		// Look through the list and find by name
		for(Member m: members)
		{
			if(m != null && m.getName().equalsIgnoreCase(name))
			{
				System.out.println(m);
				return;
			}
		}
		// If there is no name present then output a simple message
		System.out.println("No Member Was Found With That Name!");
	}
	
	// Method for the GUI later, getMembers()
	public Member[] getMembers()
	{
		return members;
	}
}

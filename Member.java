package GymManager;
// group number 
public class Member 
{
	// Instance variables of Member characteristics 
	private String name; 
	private Sex sex; 
	private int age; 
	private GymFocus focus; 
	
	// Default Constructor 
	public Member()
	{
		// Default parameters with default values  
		this.name = "Unknown"; 
		this.sex = sex.UNKNOWN; 
		this.age = 0; 
		this.focus = focus.UNKNOWN; 
	}
	
	// Parameterized Constructor 
	public Member(String name, Sex sex, int age, GymFocus focus)
	{
		// Parameterized values 
		setName(name);
		setSex(sex);
		setAge(age);
		setFocus(focus);
	}
	
	
	// Getters
	public String getName() { return name; }
	public Sex getSex() { return sex; }
	public int getAge() { return age; }
	public GymFocus getGymFocus() { return focus; }
	
	// Setters 
	public void setName(String name)
	{
		if(name == null || name.trim().isEmpty())
		{
			this.name = "Unknown";
		}
		else
		{
			this.name = name;
		}
		
	}
	
	public void setSex(Sex sex)
	{
		this.sex = sex;
	}
	
	public void setAge(int age)
	{
		if(age <= 0)
		{
			this.age = 0;
		}
		else
		{
			this.age = age;
		}
	}
	
	public void setFocus(GymFocus focus)
	{
		this.focus = focus;
	}
	
	// ToString | How the infomation will be presented for the Member
	public String toString()
	{
		return "Member Name: " + name + "\n" +
				"Sex: " + sex + "\n" +
				"Age: " + age + "\n" +
				"Focus: " + focus + "\n";
	}
	
	// Equals | +equals(o:Member) : boolean
	public boolean equals(Member o)
	{
		if(o == null) return false;
		
		return this.name.equalsIgnoreCase(o.name)
				&& this.sex == o.sex
				&& this.age == o.age
				&& this.focus == o.focus;
	}
	
}

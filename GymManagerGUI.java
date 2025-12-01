package GymManager;
// Group 7 
import javax.swing.*;
import java.awt.*;

public class GymManagerGUI extends JFrame
{
	
	// Code to reference the manager, will be used later to call methods
    private GymManager manager;

    
    private DefaultListModel<Member> memberListModel;
    private JList<Member> memberJList;
    
    // Code of the private buttons that will be used
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton searchButton;

	
	public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> 
        {
            GymManager manager = new GymManager();
            GymManagerGUI program = new GymManagerGUI();
            
            program.manager = manager;
            
            program.setTitle("Gym Manager");
            
            // Creation of the display for the list 
            program.memberListModel = new DefaultListModel<>();
            program.memberJList = new JList<>(program.memberListModel);
            
            // Creation of the different buttons the user can click
            program.addButton = new JButton("Add Member");
            program.updateButton = new JButton("Update Member");
            program.deleteButton = new JButton("Delete Member");
            program.searchButton = new JButton("Search Member");

            // Creation of list and buttons at the bottom 
            program.setLayout(new BorderLayout());

            program.add(new JScrollPane(program.memberJList), BorderLayout.CENTER);
            
            // Adding the button into the screen 
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(program.addButton);
            buttonPanel.add(program.updateButton);
            buttonPanel.add(program.deleteButton);
            buttonPanel.add(program.searchButton);
            program.add(buttonPanel, BorderLayout.SOUTH);

            // Creating the button activation 
            program.addButton.addActionListener(e -> program.addMemberButton());
            program.updateButton.addActionListener(e -> program.updateMemberButton());
            program.deleteButton.addActionListener(e -> program.deleteMemberButton());
            program.searchButton.addActionListener(e -> program.searchMemberButton());
            
            program.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            program.setSize(600, 600);
            program.setLocationRelativeTo(null);
            
            program.startApp();
        });
    }
	
	

   
    // Method to start the app, startApp() , listMembers() is to be invoked
    public void startApp()
    {
        listMembers();
        setVisible(true);
    }

    public void listMembers()
    {
    	memberListModel.clear();
    	// create the list that holds the member
    	Member[] members = manager.getMembers();
    	
    	// make sure the list is not empty 
    	if(members == null)
    	{
    		return;
    	}
    	
    	// Adds all the members to the display
    	for(Member member : members)
    	{
    		if(member != null)
    		{
    			memberListModel.addElement(member);   
    		}
    	}
    }
    // Input fields the different fields of data 
    	// Name Input 
    public String nameInput(String message)
    {
   
    	String input =  JOptionPane.showInputDialog(this, message, "ENTER YOUR NAME", JOptionPane.QUESTION_MESSAGE);
    
    	// check to see if the cancel button was clicked
    	if(input == null)
    	{
    		return null;
    	}
    	
    	return input;
    }
    
    	// Gender Input 
    public Sex sexInput()
    {
    	String[] options = {"Male", "Female", "Other"};
    	
    	String choice = (String) JOptionPane.showInputDialog(
                this, "Select Gender: ", "ENTER A GENDER",
                JOptionPane.QUESTION_MESSAGE, null, options,
                options[0]);
    
    	return Sex.valueOf(choice.toUpperCase());
    }
    	// Age Input 
    public int ageInput()
    {
    	// Condition to make sure the age input is correct 
    	while(true)
    	{
        	String input =  JOptionPane.showInputDialog(this, "ENTER YOUR AGE", "Enter your age: ", JOptionPane.QUESTION_MESSAGE);
        	
        	// if the user cancels, it will default to 0
        	if(input == null)
        	{
        		return 0;
        	}
        	// Try and Catch to make sure the input is correct 
        	try
        	{
        		int age = Integer.parseInt(input);
        		
     
        		
        		if(age <= 0)
        		{
                	JOptionPane.showMessageDialog(this, "INVALID AGE.", "Invalid Age", JOptionPane.ERROR_MESSAGE);

        		}
        		else if(age < 18)
        		{
                	JOptionPane.showMessageDialog(this, "YOU ARE UNDERAGE! YOU NEED A PARENT!", "Invalid Age", JOptionPane.ERROR_MESSAGE);
                	
        		}
        		else if(age > 100)
        		{
        			JOptionPane.showMessageDialog(
                            this, "PLEASE ENTER A REALISTIC AGE (1-100).",
                            "Invalid Age", JOptionPane.ERROR_MESSAGE);
        		}
        		else
        		{
        			return age;
        		}
        	}
        	catch(NumberFormatException e)
        	{
        		JOptionPane.showMessageDialog(this, "PLEASE ENTER A VALID AGE.", "Invalid Age", JOptionPane.ERROR_MESSAGE);
        	}
    	}
    }
    
    	// Focus Input 
    public GymFocus focusInput()
    {
    	String[] options = {"Weights", "Cardio", "Yoga", "Pilates", "HITT", "Dance", "Other"};
    
    	String choice = (String) JOptionPane.showInputDialog(
                this, "Select Gym Focus: ", "ENTER A GYM FOCUS",
                JOptionPane.QUESTION_MESSAGE, null, options,
                options[0]);
    	
    	return GymFocus.valueOf(choice.toUpperCase());
    }

    
    // Methods to add the functionality to the Buttons 
    	// Method to add a new member
    public void addMemberButton()
    {
    	// Message to message to ask for the name 
    	String name = nameInput("ENTER NEW MEMBER NAME: ");
    	
    	if(name == null || name.trim().isEmpty())
    	{
    		return; 
    	}
    	
    	// Code to call the other input fields 
    	Sex gender = sexInput();
    	int age = ageInput();
    	GymFocus focus = focusInput();
    	
    	// After all the data is given, create a new object
    	Member newMember = new Member(name, gender, age, focus);
    	
    	// Use gymManger to add the member to the list 
    	manager.addMember(newMember);
    	
    	// Automatically refresh the list 
    	listMembers();
    }
    	// Method to update a inputed member 
    public void updateMemberButton()
    {
    	// Overall Idea: Make sure the member is in the database, and then ask what they want to change 
    	
    	// Making sure the member is in the list 
    	String name; 
    	Member existingMember;
    	
    	while(true)
    	{
    		name = nameInput("ENTER NAME OF MEMBER TO UPDATE: ");
    		
    		if(name == null || name.trim().isEmpty())
    		{
    			return;
    		}
    		
    		// method searches to the list to see if the member is present 
    		existingMember = manager.findMemberByName(name);
    		
    		if(existingMember != null)
    		{
    			break;
    		}
    		
    		JOptionPane.showMessageDialog(this, "NO MEMBER FOUND! TRY AGAIN!", "Name Not Found", JOptionPane.WARNING_MESSAGE);
    	}
    	
		// get the current values and update them later if needed
		Sex currSex = existingMember.getSex();
		int currAge = existingMember.getAge();
		GymFocus currFocus = existingMember.getGymFocus();
		
		// New options for the user to click 
		
		String [] userOptions = {"Skip", "Update"};
 
    		// Input to show the current gender and ask if user wants to update it 
		
		int choice = JOptionPane.showOptionDialog(
				this, "CURRENT GENDER: " + currSex + "\nDO YOU WANT TO CHANGE THIS?", "Update Gender", 
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, 
				null, userOptions, userOptions[1]);
		
		if (choice == 1)
		{
			currSex = sexInput();
		}
		
		// Input to show the current age and ask if user wants to update it 
		choice = JOptionPane.showOptionDialog(
				this, "CURRENT AGE: " + currAge + "\nDO YOU WANT TO CHANGE THIS?", "Update Age", 
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, 
				null, userOptions, userOptions[1]);
		
		if (choice == 1)
		{
			currAge = ageInput();
		}
		// Input to show the current gym focus and ask if user wants to update it 
		
		choice = JOptionPane.showOptionDialog(
				this, "CURRENT GYM FOCUS: " + currFocus + "\nDO YOU WANT TO CHANGE THIS?", "Update Gym Focus", 
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, 
				null, userOptions, userOptions[1]);
		
		if (choice == 1)
		{
			currFocus = focusInput();
		}
		
		// Code to construct a new class and refresh the list 
		Member updatedMember = new Member(existingMember.getName(), currSex, currAge, currFocus);
		manager.updateMember(updatedMember);
		listMembers();
    		
    	}
    // Method to delete a user based on their name 
    public void deleteMemberButton()
    {
    	// First makes sure that the user is in the database 
    	String name; 
    	Member existingMember;
    	
    	// Loop to find the member within the list, should already exist 
    	
    	while(true)
    	{
    		name = nameInput("ENTER NAME OF MEMBER TO DELETE: ");
    		
    		if(name == null || name.trim().isEmpty())
    		{
    			return;
    		}
    		
    		// method searches to the list to see if the member is present 
    		existingMember = manager.findMemberByName(name);
    		
    		if(existingMember != null)
    		{
    			break;
    		}
    		
    		JOptionPane.showMessageDialog(this, "NO MEMBER FOUND! TRY AGAIN!", "Name Not Found", JOptionPane.WARNING_MESSAGE);
    	}
    	
    	// Method from manager to delete the entry of that Member
    	manager.removeMember(existingMember.getName());
    	listMembers();
    }
    
    // Method to search a member in the list, the member must already exist 
    public void searchMemberButton()
    {
    	// Code to check if the user is in the list 
    	String name; 
    	Member existingMember;
    	
    	// Loop to find the member within the list, should already exist 
    	
    	while(true)
    	{
    		name = nameInput("ENTER NAME OF MEMBER TO SEARCH: ");
    		
    		if(name == null || name.trim().isEmpty())
    		{
    			return;
    		}
    		
    		// method searches to the list to see if the member is present 
    		existingMember = manager.findMemberByName(name);
    		
    		if(existingMember != null)
    		{
    			break;
    		}
    		
    		JOptionPane.showMessageDialog(this, "NO MEMBER FOUND! TRY AGAIN!", "Name Not Found", JOptionPane.WARNING_MESSAGE);
    	}
    	
    	// If the member were to exist, then we can show their details 
    	JOptionPane.showMessageDialog(this, existingMember.toString(), 
    			"MEMBER FOUND!", JOptionPane.INFORMATION_MESSAGE);
    }
}



package GymManager;

import javax.swing.*;
import java.awt.*;

/**
 * Simple GUI for testing GymManager.
 * Not fancy – just enough to add / update / delete / search / list members.
 */
public class GymManagerGUI extends JFrame
{
    private GymManager manager;

    // GUI components
    private DefaultListModel<String> memberListModel;
    private JList<String> memberList;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton refreshButton;

    // ---------------- Constructor ----------------
    public GymManagerGUI(GymManager manager)
    {
        super("Gym Manager - Test GUI");
        this.manager = manager;

        // Create components
        memberListModel = new DefaultListModel<>();
        memberList = new JList<>(memberListModel);

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        searchButton = new JButton("Search");
        refreshButton = new JButton("Refresh");

        // Layout
        setLayout(new BorderLayout());

        // Center: list of members
        add(new JScrollPane(memberList), BorderLayout.CENTER);

        // Bottom: buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> addClick());
        updateButton.addActionListener(e -> updateClick());
        deleteButton.addActionListener(e -> deleteClick());
        searchButton.addActionListener(e -> searchClick());
        refreshButton.addActionListener(e -> refreshList());

        // Frame settings
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null); // center on screen
    }

    // Call this to show the window
    public void startApp()
    {
        refreshList();
        setVisible(true);
    }

    // -------------- Helper: refresh the JList --------------
    private void refreshList()
    {
        memberListModel.clear();
        Member[] members = manager.getMembers();

        for (Member m : members)
        {
            if (m != null)
            {
                // Each entry is a simple one-line summary
                memberListModel.addElement(
                        m.getName() + " | " + m.getSex() +
                        " | age " + m.getAge() +
                        " | " + m.getGymFocus());
            }
        }
    }

    // -------------- Add Member --------------
    private void addClick()
    {
        String name = JOptionPane.showInputDialog(this, "Enter name:");
        if (name == null) return; // cancel pressed

        String sexStr = JOptionPane.showInputDialog(this,
                "Enter sex (MALE/FEMALE/OTHER/UNKNOWN):");
        if (sexStr == null) return;
        Sex sex = Sex.valueOf(sexStr.toUpperCase());

        String ageStr = JOptionPane.showInputDialog(this, "Enter age:");
        if (ageStr == null) return;
        int age = Integer.parseInt(ageStr);

        String focusStr = JOptionPane.showInputDialog(this,
                "Enter focus (WEIGHTS/CARDIO/YOGA/PILATES/HITT/DANCE/UNKNOWN):");
        if (focusStr == null) return;
        GymFocus focus = GymFocus.valueOf(focusStr.toUpperCase());

        Member m = new Member(name, sex, age, focus);
        manager.addMember(m);
        refreshList();
    }

    // -------------- Update Member --------------
    private void updateClick()
    {
        String name = JOptionPane.showInputDialog(this,
                "Enter the name of the member to update:");
        if (name == null) return;

        String sexStr = JOptionPane.showInputDialog(this,
                "Enter new sex (MALE/FEMALE/OTHER/UNKNOWN):");
        if (sexStr == null) return;
        Sex sex = Sex.valueOf(sexStr.toUpperCase());

        String ageStr = JOptionPane.showInputDialog(this,
                "Enter new age:");
        if (ageStr == null) return;
        int age = Integer.parseInt(ageStr);

        String focusStr = JOptionPane.showInputDialog(this,
                "Enter new focus (WEIGHTS/CARDIO/YOGA/PILATES/HITT/DANCE/UNKNOWN):");
        if (focusStr == null) return;
        GymFocus focus = GymFocus.valueOf(focusStr.toUpperCase());

        Member updated = new Member(name, sex, age, focus);
        manager.updateMember(updated);
        refreshList();
    }

    // -------------- Delete Member --------------
    private void deleteClick()
    {
        String name = JOptionPane.showInputDialog(this,
                "Enter the name of the member to delete:");
        if (name == null) return;

        manager.removeMember(name);
        refreshList();
    }

    // -------------- Search Member --------------
    private void searchClick()
    {
        String name = JOptionPane.showInputDialog(this,
                "Enter the name of the member to search:");
        if (name == null) return;

        // Use your existing console method for now
        // but also show a dialog if found
        Member[] members = manager.getMembers();
        for (Member m : members)
        {
            if (m != null && m.getName().equalsIgnoreCase(name))
            {
                JOptionPane.showMessageDialog(this, m.toString(),
                        "Member Found", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "No member found with that name.",
                "Not Found", JOptionPane.WARNING_MESSAGE);
    }

    // -------------- Simple test main for the GUI --------------
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {
            GymManager manager = new GymManager();
            GymManagerGUI gui = new GymManagerGUI(manager);
            gui.startApp();
        });
    }
}

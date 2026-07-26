import java.util.ArrayList; 
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;
import java.awt.event.KeyListener;
import java.awt.event.*;
import java.awt.Dimension;
import java.io.*;
import javax.swing.JFileChooser;
import java.awt.BorderLayout;

/**
 * Description of class GymGUI:- 
 *
 * @author (Lahana Lawaju)
 * @author university_Id (24046776)
 */

public class GymGUI 
{
     //I have Declared GUI Components 
     private JFrame Frame;
     private JLabel titleLabel,idLabel,nameLabel,locationLabel,phoneLabel,genderLabel,emailLabel,DOBlabel,memberShipStartDateLabel,referralSourceLabel,paidAmountLabel,planLabel,priceLabel,paydueAmountLabel;
     private JTextField idField, nameField, phoneField,genderField, locationField,emailField,DOBField,referralSourceField, paidAmountField,priceField,payDueAmountField,removalReasonField;
     private JComboBox<String> dobDayComboBox, dobMonthComboBox, dobYearComboBox, msDayComboBox, msMonthComboBox, msYearComboBox, planComboBox;
     private JRadioButton maleRadioButton, femaleRadioButton;
     private JButton addRegularButton, addPremiumButton, activateMembershipButton, deactivateMembershipButton, markAttendanceButton, revertRegularButton, revertPremiumButton, displayMembersButton, clearButton, saveButton, backButton;
   
    //Creating the array list of GymMember (Super class) to add subclasses objects.
     private static ArrayList<GymMember> member=new ArrayList<>();
     
    public static void MemberInfo() {
    JFrame memberFrame = new JFrame("Gym Member Information");
    memberFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    memberFrame.setLayout(null);
    memberFrame.setSize(850, 700); // Increased size to accommodate all components

    // Title Label
    JLabel titleLabel = new JLabel("Gym Member Registration", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Georgia", Font.BOLD, 24));
    titleLabel.setBounds(150, 20, 500, 30);
    memberFrame.add(titleLabel);

    // Personal Information Section
    JPanel personalInfoPanel = new JPanel(null);
    personalInfoPanel.setBorder(BorderFactory.createTitledBorder("Personal Information"));
    personalInfoPanel.setBounds(30, 60, 770, 220);
    memberFrame.add(personalInfoPanel);

    // ID Field
    JLabel idLabel = new JLabel("Member ID:");
    idLabel.setBounds(20, 30, 100, 20);
    personalInfoPanel.add(idLabel);
    
    JTextField idField = new JTextField();
    idField.setBounds(150, 30, 200, 25);
    personalInfoPanel.add(idField);

    // Name Field
    JLabel nameLabel = new JLabel("Full Name:");
    nameLabel.setBounds(20, 70, 100, 20);
    personalInfoPanel.add(nameLabel);
    
    JTextField nameField = new JTextField();
    nameField.setBounds(150, 70, 200, 25);
    personalInfoPanel.add(nameField);

    // Location Field
    JLabel locationLabel = new JLabel("Location:");
    locationLabel.setBounds(20, 110, 100, 20);
    personalInfoPanel.add(locationLabel);
    
    JTextField locationField = new JTextField();
    locationField.setBounds(150, 110, 200, 25);
    personalInfoPanel.add(locationField);

    // Phone Field
    JLabel phoneLabel = new JLabel("Phone:");
    phoneLabel.setBounds(20, 150, 100, 20);
    personalInfoPanel.add(phoneLabel);
    
    JTextField phoneField = new JTextField();
    phoneField.setBounds(150, 150, 200, 25);
    personalInfoPanel.add(phoneField);

    // Gender Radio Buttons
    JLabel genderLabel = new JLabel("Gender:");
    genderLabel.setBounds(400, 30, 100, 20);
    personalInfoPanel.add(genderLabel);
    
    JRadioButton maleRadioButton = new JRadioButton("Male");
    maleRadioButton.setBounds(500, 30, 80, 20);
    personalInfoPanel.add(maleRadioButton);
    
    JRadioButton femaleRadioButton = new JRadioButton("Female");
    femaleRadioButton.setBounds(580, 30, 80, 20);
    personalInfoPanel.add(femaleRadioButton);
    
    ButtonGroup genderGroup = new ButtonGroup();
    genderGroup.add(maleRadioButton);
    genderGroup.add(femaleRadioButton);

    // Email Field
    JLabel emailLabel = new JLabel("Email:");
    emailLabel.setBounds(400, 70, 100, 20);
    personalInfoPanel.add(emailLabel);
    
    JTextField emailField = new JTextField();
    emailField.setBounds(500, 70, 200, 25);
    personalInfoPanel.add(emailField);

    // Date of Birth Fields
    JLabel dobLabel = new JLabel("Date of Birth:");
    dobLabel.setBounds(400, 110, 100, 20);
    personalInfoPanel.add(dobLabel);
    
    // DOB Day
    String[] days = new String[31];
    for (int i = 0; i < 31; i++) days[i] = String.format("%02d", i + 1);
    JComboBox<String> dobDayComboBox = new JComboBox<>(days);
    dobDayComboBox.setBounds(500, 110, 70, 25);
    personalInfoPanel.add(dobDayComboBox);
    
    // DOB Month
    String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    JComboBox<String> dobMonthComboBox = new JComboBox<>(months);
    dobMonthComboBox.setBounds(570, 110, 85, 25);
    personalInfoPanel.add(dobMonthComboBox);
    
    // DOB Year
    String[] years = new String[100];
    int currentYear = java.time.Year.now().getValue();
    for (int i = 0; i < 100; i++) years[i] = Integer.toString(currentYear - i);
    JComboBox<String> dobYearComboBox = new JComboBox<>(years);
    dobYearComboBox.setBounds(660, 110, 100, 25);
    personalInfoPanel.add(dobYearComboBox);

    // Membership Start Date Fields
    JLabel msLabel = new JLabel("Membership Start:");
    msLabel.setBounds(400, 150, 100, 20);
    personalInfoPanel.add(msLabel);
    
    // MS Day
    JComboBox<String> msDayComboBox = new JComboBox<>(days);
    msDayComboBox.setBounds(500, 150, 70, 25);
    personalInfoPanel.add(msDayComboBox);
    
    // MS Month
    JComboBox<String> msMonthComboBox = new JComboBox<>(months);
    msMonthComboBox.setBounds(570, 150, 85, 25);
    personalInfoPanel.add(msMonthComboBox);
    
    // MS Year
    JComboBox<String> msYearComboBox = new JComboBox<>(years);
    msYearComboBox.setBounds(660, 150, 100, 25);
    personalInfoPanel.add(msYearComboBox);

    // Membership Type Section
    JPanel membershipPanel = new JPanel(null);
    membershipPanel.setBorder(BorderFactory.createTitledBorder("Membership Type"));
    membershipPanel.setBounds(30, 300, 730, 100);
    memberFrame.add(membershipPanel);

    // Regular Member Button
    JButton addRegularButton = new JButton("Add Regular Member");
    addRegularButton.setBounds(50, 30, 200, 40);
    membershipPanel.add(addRegularButton);
    
    // Premium Member Button
    JButton addPremiumButton = new JButton("Add Premium Member");
    addPremiumButton.setBounds(300, 30, 200, 40);
    membershipPanel.add(addPremiumButton);

    // Action Buttons Panel
    JPanel actionPanel = new JPanel(null);
    actionPanel.setBounds(30, 420, 770, 200);
    memberFrame.add(actionPanel);

    // Save Button
    JButton saveButton = new JButton("SAVE");
    saveButton.setBounds(50, 20, 150, 40);
    actionPanel.add(saveButton);

    // Clear Button
    JButton clearButton = new JButton("CLEAR");
    clearButton.setBounds(250, 20, 150, 40);
    actionPanel.add(clearButton);

    // Display Button
    JButton displayMembersButton = new JButton("DISPLAY");
    displayMembersButton.setBounds(450, 20, 150, 40);
    actionPanel.add(displayMembersButton);

    // Back Button
    JButton backButton = new JButton("BACK");
    backButton.setBounds(550, 80, 150, 40);
    actionPanel.add(backButton);

    // Action Listeners
    // Clear Button Action
    clearButton.addActionListener(e -> {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        genderGroup.clearSelection();
        dobDayComboBox.setSelectedIndex(0);
        dobMonthComboBox.setSelectedIndex(0);
        dobYearComboBox.setSelectedIndex(0);
        msDayComboBox.setSelectedIndex(0);
        msMonthComboBox.setSelectedIndex(0);
        msYearComboBox.setSelectedIndex(0);
    });

    // Save Button Action
    saveButton.addActionListener(e -> {
        try {
            if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
                locationField.getText().isEmpty() || phoneField.getText().isEmpty()) {
                throw new IllegalArgumentException("All fields must be filled.");
            }
            
            int id = Integer.parseInt(idField.getText());
            if (id < 0) throw new IllegalArgumentException("ID cannot be negative.");
            
            if (!nameField.getText().matches("[a-zA-Z ]+")) {
                throw new IllegalArgumentException("Name must contain only letters and spaces.");
            }
            
            if (!locationField.getText().matches("[a-zA-Z0-9 ,.-]+")) {
                throw new IllegalArgumentException("Address contains invalid characters.");
            }
            
            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String gender = maleRadioButton.isSelected() ? "Male" : "Female";
            String dob = dobYearComboBox.getSelectedItem() + "-" + 
                        dobMonthComboBox.getSelectedItem() + "-" + 
                        dobDayComboBox.getSelectedItem();
            String membershipStartDate = msYearComboBox.getSelectedItem() + "-" + 
                                      msMonthComboBox.getSelectedItem() + "-" + 
                                      msDayComboBox.getSelectedItem();
            
            // Check if member already exists
            for (GymMember m : member) {
                if (m.getId() == id) {
                    JOptionPane.showMessageDialog(memberFrame, 
                        "Member with ID " + id + " already exists", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Create member (type will be determined when they click Regular/Premium button)
            JOptionPane.showMessageDialog(memberFrame, 
                "Member information saved. Now select membership type.", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(memberFrame, 
                "Invalid ID format. Please enter numbers only.", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(memberFrame, 
                ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    // Display Button Action
    displayMembersButton.addActionListener(e -> {
        if (member.isEmpty()) {
            JOptionPane.showMessageDialog(memberFrame, 
                "No members to display.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder info = new StringBuilder();
        for (GymMember m : member) {
            info.append("ID: ").append(m.getId()).append("\n");
            info.append("Name: ").append(m.getName()).append("\n");
            info.append("Location: ").append(m.getLocation()).append("\n");
            info.append("Phone: ").append(m.getPhone()).append("\n");
            info.append("Email: ").append(m.getEmail()).append("\n");
            info.append("Gender: ").append(m.getGender()).append("\n");
            info.append("DOB: ").append(m.getDOB()).append("\n");
            info.append("Start Date: ").append(m.getMembershipStartDate()).append("\n\n");
        }
        
        JTextArea textArea = new JTextArea(info.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        JOptionPane.showMessageDialog(memberFrame, scrollPane, 
            "Member Information", JOptionPane.INFORMATION_MESSAGE);
    });

    // Regular Member Button Action
    addRegularButton.addActionListener(e -> {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String gender = maleRadioButton.isSelected() ? "Male" : "Female";
            String dob = dobYearComboBox.getSelectedItem() + "-" + 
                       dobMonthComboBox.getSelectedItem() + "-" + 
                       dobDayComboBox.getSelectedItem();
            String membershipStartDate = msYearComboBox.getSelectedItem() + "-" + 
                                      msMonthComboBox.getSelectedItem() + "-" + 
                                      msDayComboBox.getSelectedItem();
            
            // Create RegularMember
            RegularMember regularMember = new RegularMember(
                id, name, location, phone, email,
                gender, dob, membershipStartDate, ""
            );
            member.add(regularMember);
            
            memberFrame.setVisible(false);
            regularGui(id, name);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(memberFrame, 
                "Please fill all fields correctly before selecting membership type.", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    // Premium Member Button Action
    addPremiumButton.addActionListener(e -> {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String gender = maleRadioButton.isSelected() ? "Male" : "Female";
            String dob = dobYearComboBox.getSelectedItem() + "-" + 
                       dobMonthComboBox.getSelectedItem() + "-" + 
                       dobDayComboBox.getSelectedItem();
            String membershipStartDate = msYearComboBox.getSelectedItem() + "-" + 
                                      msMonthComboBox.getSelectedItem() + "-" + 
                                      msDayComboBox.getSelectedItem();
            
            // Create PremiumMember
            PremiumMember premiumMember = new PremiumMember(
                id, name, location, phone, email,
                gender, dob, membershipStartDate, ""
            );
            member.add(premiumMember);
            
            memberFrame.setVisible(false);
            PremiumGui(id, name);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(memberFrame, 
                "Please fill all fields correctly before selecting membership type.", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    // Back Button Action
    backButton.addActionListener(e -> {
        intro();
        memberFrame.setVisible(false);
    });

    memberFrame.setVisible(true);
    
   }
     
    public static void regularGui(int memberId, String memberName){
    JFrame regularFrame;
    JLabel titleLabel, referralSourceLabel, planLabel, priceLabel;
    JTextField priceField, referralSourceField;
    JComboBox<String> planComboBox;
    JButton addRegularButton, addPremiumButton, activateMembershipButton, deactivateMembershipButton, 
            markAttendanceButton, revertRegularButton, displayMembersButton, clearButton, backButton;
 
    //Creating the main regularFrame for the application
    regularFrame = new JFrame("Regular member");
    regularFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    regularFrame.setLayout(null);
    regularFrame.setSize(800,600);

    //Adding the label for title
    titleLabel = new JLabel("Regular Member - " + memberName + " (ID: " + memberId + ")", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Georgia", Font.BOLD, 20));
    titleLabel.setBounds(150, 10, 500, 30);
    regularFrame.add(titleLabel);
    
    //Creating and adding label for referral source
    referralSourceLabel = new JLabel("Referral Source:");
    referralSourceLabel.setBounds(50, 60, 100, 20);
    regularFrame.add(referralSourceLabel);
    
    //Creating and adding text field for referral source
    referralSourceField = new JTextField();
    referralSourceField.setBounds(200, 60, 250, 25);
    regularFrame.add(referralSourceField);

    //Creating Right-side panel for plan selection with various other buttons
    JPanel rightPanel = new JPanel();
    rightPanel.setLayout(null);
    rightPanel.setBounds(500, 60, 250, 250);
    rightPanel.setBorder(BorderFactory.createTitledBorder("Plan Selection"));

    // Plan Label
    planLabel = new JLabel("Choose Plan:");
    planLabel.setBounds(10, 20, 100, 20);
    rightPanel.add(planLabel);

    // Plan ComboBox
    String[] plans = {"Basic", "Standard", "Dulex"};
    planComboBox = new JComboBox<>(plans);
    planComboBox.setBounds(10, 45, 200, 25);
    rightPanel.add(planComboBox);
    
    // Price Label
    priceLabel = new JLabel("Price:");
    priceLabel.setBounds(10, 75, 100, 20);
    rightPanel.add(priceLabel);

    // Price Field (uneditable)
    priceField = new JTextField();
    priceField.setBounds(10, 100, 200, 25);
    priceField.setEditable(false);
    rightPanel.add(priceField);
    
    // Add action listener to update price when plan changes
    planComboBox.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e) {
            String selectedPlan = (String) planComboBox.getSelectedItem();
            String price = "";
            
            switch (selectedPlan) {
                case "Basic":
                    price = "Rs 6500";
                    break;
                case "Standard":
                    price = "Rs 12500";
                    break;
                case "Dulex":
                    price = "Rs 18500";
                    break;
            }
            priceField.setText(price);
        }
    });

    //Adding Display Button
    displayMembersButton = new JButton("DISPLAY");
    displayMembersButton.setBounds(10, 130, 200, 25);
    rightPanel.add(displayMembersButton);
    
    //Handling Display button
    displayMembersButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (member.isEmpty()) {
                JOptionPane.showMessageDialog(regularFrame, "No members to display.");
                return;
            }

            StringBuilder info = new StringBuilder();
            info.append("=== Regular Members ===\n");
        
            for (GymMember m : member) {
                if (m instanceof RegularMember) {
                    RegularMember rm = (RegularMember) m;
                    info.append("ID: ").append(rm.getId()).append("\n");
                    info.append("Name: ").append(rm.getName()).append("\n");
                    info.append("Plan: ").append(rm.getPlan()).append("\n");
                    info.append("Attendance: ").append(rm.getAttendance()).append("/30\n");
                    info.append("Status: ").append(rm.getStatus() ? "Active" : "Inactive").append("\n");
                    info.append("-------------------\n");
                }
            }

            JTextArea textArea = new JTextArea(info.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(regularFrame, scrollPane, "Regular Members", JOptionPane.INFORMATION_MESSAGE);
        }
    });

    //Adding Clear Button
    clearButton = new JButton("CLEAR");
    clearButton.setBounds(10, 160, 200, 25);
    rightPanel.add(clearButton);
    // Handle clear button
    clearButton.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e) {
            planComboBox.setSelectedIndex(0);
            referralSourceField.setText("");
        } 
    });
    
    //Adding Save Button
    addRegularButton = new JButton("Save");
    addRegularButton.setBounds(10, 190, 200, 25);
    rightPanel.add(addRegularButton);
    
    // Add Regular Member Save Button event handling
    addRegularButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String referralSource = referralSourceField.getText().trim();  // Get referral source
                String plan = (String) planComboBox.getSelectedItem();
                
                // Input validation
                if (referralSource.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in referral source.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Create a new RegularMember object with the validated data
                // Get all required fields first
                String location = ""; // You should get these from your form fields
                String phone = "";
                String email = "";
                String gender = ""; 
                String dob = "";
                String startDate = "";

                RegularMember regularMember = new RegularMember(
                    memberId, memberName, location, phone, email,
                    gender, dob, startDate, referralSource
                );
                member.add(regularMember);
               
                // Show success message
                JOptionPane.showMessageDialog(null, "Regular Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Optionally clear fields
                referralSourceField.setText("");
                planComboBox.setSelectedIndex(0);
                priceField.setText("");
            } catch (Exception ex) {  
                JOptionPane.showMessageDialog(null, "Error adding member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    });
    
    // Add right panel to regularFrame
    regularFrame.add(rightPanel);
    
    //Adding button for premium member
    addPremiumButton = new JButton("Add Premium Member");
    addPremiumButton.setBounds(150, 100, 200, 30);
    regularFrame.add(addPremiumButton);
    addPremiumButton.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            PremiumGui(memberId, memberName);
        }
    });
    
    //Adding button for activating the membership
    
    
    activateMembershipButton = new JButton("Activate Membership");
    activateMembershipButton.setBounds(50, 140, 200, 30);
    regularFrame.add(activateMembershipButton);
    
    activateMembershipButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int id = memberId;
            boolean memberFound = false;
            
            for (GymMember m : member) {
                if (m.getId() == id && m instanceof RegularMember) {
                    m.activateMembership();
                    JOptionPane.showMessageDialog(regularFrame, 
                        "Regular membership activated for ID: " + id,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    memberFound = true;
                    break;
                }
            }
            
             String referralSource = referralSourceField.getText().trim();  // Get referral source 
                
                // Get all required fields first
                String location = ""; // You should get these from your form fields
                String phone = "";
                String email = "";
                String gender = ""; 
                String dob = "";
                String startDate = "";

                RegularMember regularMember = new RegularMember(
                    memberId, memberName, location, phone, email,
                    gender, dob, startDate, referralSource
                );
            if (!memberFound) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "Regular member with ID " + id + " not found",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                "Please enter a valid numeric ID",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    
    //Adding Button for deactivating the membership
    deactivateMembershipButton = new JButton("Deactivate Membership");
    deactivateMembershipButton.setBounds(260, 140, 200, 30);
    regularFrame.add(deactivateMembershipButton);
    deactivateMembershipButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int id = memberId;
            boolean memberFound = false;
            
            for (GymMember m : member) {
                if (m.getId() == id && m instanceof RegularMember) {
                    m.deactivateMembership();
                    JOptionPane.showMessageDialog(regularFrame, 
                        "Regular membership deactivated for ID: " + id,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    memberFound = true;
                    break;
                }
            }
            
            if (!memberFound) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "Regular member with ID " + id + " not found",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                "Please enter a valid numeric ID",
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    
    //Adding the button to mark the attendance of members
    markAttendanceButton = new JButton("Mark Attendance");
    markAttendanceButton.setBounds(50, 210, 200, 30);
    regularFrame.add(markAttendanceButton);
    markAttendanceButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int id = memberId;
            boolean memberFound = false;
            
            for (GymMember m : member) {
                if (m.getId() == id && m instanceof RegularMember) {
                    RegularMember rm = (RegularMember) m;
                    rm.markAttendance();
                    JOptionPane.showMessageDialog(regularFrame, 
                        "Attendance marked for ID: " + id + "\n" +
                        "Total Attendance: " + rm.getAttendance() + "\n" +
                        "Loyalty Points: " + rm.getLoyaltyPoints(),
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    memberFound = true;
                    break;
                }
            }
            
            if (!memberFound) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "Regular member with ID " + id + " not found",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                "Please enter a valid numeric ID",
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    // Add this button declaration with your other button declarations
    JButton upgradePlanButton;

    // Add this button creation and event handler (place it with your other buttons, around line 150)
    upgradePlanButton = new JButton("Upgrade Plan");
    upgradePlanButton.setBounds(270, 210, 200, 30);
    regularFrame.add(upgradePlanButton);

    // Add this action listener for the upgrade plan button
    upgradePlanButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        try {
            boolean memberFound = false;
            String selectedPlan = (String) planComboBox.getSelectedItem();
            
            for (GymMember m : member) {
                if (m.getId() == memberId && m instanceof RegularMember) {
                    RegularMember rm = (RegularMember) m;
                    
                    if (!rm.getStatus()) {
                        JOptionPane.showMessageDialog(regularFrame, 
                            "Membership is not active. Please activate first.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    String result = rm.upgradePlan(selectedPlan.toLowerCase());
                    JOptionPane.showMessageDialog(regularFrame, result,
                        "Plan Upgrade", JOptionPane.INFORMATION_MESSAGE);
                    
                    memberFound = true;
                    break;
                }
            }
            
            if (!memberFound) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "Regular member with ID " + memberId + " not found",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                "Error upgrading plan: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    //Adding button to revert membership
    revertRegularButton = new JButton("Revert Regular Member");
    revertRegularButton.setBounds(160, 250, 200, 30);
    regularFrame.add(revertRegularButton);
    revertRegularButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            for (GymMember m : member) {
                if (m.getId() == memberId && m instanceof RegularMember) {
                    member.remove(m);
                    JOptionPane.showMessageDialog(regularFrame, "Membership has been reverted");
                    return;
                }
            }
            JOptionPane.showMessageDialog(regularFrame, "Member not found.");
        }
    });
    
        //Adding button to go previous frame
        backButton = new JButton("Back");
        backButton.setBounds(600, 500, 120, 30);
        regularFrame.add(backButton);
        backButton.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            MemberInfo();
            regularFrame.setVisible(false);
            }
        });
      
    JButton saveToFileButton= new JButton("Save to File");
    saveToFileButton.setBounds(50, 350, 150, 30);
    regularFrame.add(saveToFileButton);

    // File operation listeners
    saveToFileButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            // Create a header string with formatted columns
            String header = String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n",
                "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", 
                "Plan", "Price", "Attendance", "Loyalty Points", "Active", 
                "Full Payment", "Discount", "Net Paid");
            
            // Create a string builder to hold all member data
            StringBuilder content = new StringBuilder();
            content.append(header);
            
            // Add each member's details
            for (GymMember m : member) {
                String plan = "";
                String price = "";
                String fullPayment = "";
                String discount = "";
                String netPaid = "";
                
                if (m instanceof RegularMember) {
                    RegularMember rm = (RegularMember) m;
                    plan = rm.getPlan();
                    price = String.valueOf(rm.getPrice());
                    fullPayment = "N/A";
                    discount = "N/A";
                    netPaid = "N/A";
                } else if (m instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) m;
                    plan = "Premium";
                    price = "50000";
                    discount = String.valueOf(pm.getDiscountAmount());
                    netPaid = String.valueOf(pm.getPaidAmount());
                }
                
                String line = String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10d %-15.1f %-10s %-15s %-15.2f %-15.2f\n",
                    m.getId(), m.getName(), m.getLocation(), m.getPhone(), m.getEmail(),
                    m.getMembershipStartDate(), plan, price, m.getAttendance(),
                    m.getLoyaltyPoints(), m.getStatus() ? "Yes" : "No",
                    fullPayment, Double.parseDouble(discount), Double.parseDouble(netPaid));
                
                content.append(line);
            }
            
            // Write to file
            try (PrintWriter writer = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
                writer.write(content.toString());
                JOptionPane.showMessageDialog(regularFrame, 
                    "Member details saved to MemberDetails.txt successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "Error saving file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                "Error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    
    JButton readFromFileButton= new JButton("Read from File");
    readFromFileButton.setBounds(220, 350, 150, 30);
    regularFrame.add(readFromFileButton);
    readFromFileButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            // Create a new frame to display the file content
            JFrame fileFrame = new JFrame("Member Details from File");
            fileFrame.setSize(1000, 600);
            fileFrame.setLayout(new BorderLayout());
            
            // Create a text area to display the content
            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            JScrollPane scrollPane = new JScrollPane(textArea);
            
            // Read the file
            try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "File not found. Please save data first.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(regularFrame, 
                    "Error reading file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Add components to frame and display
            fileFrame.add(scrollPane, BorderLayout.CENTER);
            fileFrame.setLocationRelativeTo(regularFrame);
            fileFrame.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(regularFrame, 
                "Error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });

    backButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            MemberInfo();
            regularFrame.setVisible(false);
        }
    });

    regularFrame.setVisible(true);

  }
    
    public static void PremiumGui(int memberId, String memberName) {
    JFrame premiumFrame;
    JTextField personalTrainerField;
    JTextField premiumChargeField, paidAmountField, discountAmountField, payDueAmountField, PayField;
    JButton activateMember, deactivateMember, RevertMember, MarkAttendence;
    JButton clearButton, DisplayButton, backButton, payButton;
    PremiumMember premium = null;

    premiumFrame = new JFrame("Premium Member - " + memberName + " (ID: " + memberId + ")");
    premiumFrame.setSize(900, 700);
    premiumFrame.setLayout(null);

    Font font = new Font("SansSerif", Font.PLAIN, 14);

    // Personal Trainer Input
    JLabel lblTrainer = new JLabel("Personal Trainer:");
    lblTrainer.setBounds(30, 30, 120, 25);
    premiumFrame.add(lblTrainer);
    personalTrainerField = new JTextField();
    personalTrainerField.setBounds(160, 30, 200, 25);
    premiumFrame.add(personalTrainerField);

    // RIGHT PANEL (Payment Info)
    JPanel rightPanel = new JPanel(null);
    rightPanel.setBorder(BorderFactory.createTitledBorder("Payment Info"));
    rightPanel.setBounds(370, 20, 290, 180);
    premiumFrame.add(rightPanel);

    JLabel lblCharge = new JLabel("Premium Charge:");
    lblCharge.setBounds(20, 25, 120, 25);
    rightPanel.add(lblCharge);
    premiumChargeField = new JTextField("50000");
    premiumChargeField.setEditable(false);
    premiumChargeField.setBounds(150, 25, 120, 25);
    rightPanel.add(premiumChargeField);

    JLabel lblPaid = new JLabel("Paid Amount:");
    lblPaid.setBounds(20, 60, 120, 25);
    rightPanel.add(lblPaid);
    paidAmountField = new JTextField("0");
    paidAmountField.setEditable(false);
    paidAmountField.setBounds(150, 60, 120, 25);
    rightPanel.add(paidAmountField);

    JLabel lblDiscount = new JLabel("Discount Amount:");
    lblDiscount.setBounds(20, 95, 120, 25);
    rightPanel.add(lblDiscount);
    discountAmountField = new JTextField("0");
    discountAmountField.setEditable(false);
    discountAmountField.setBounds(150, 95, 120, 25);
    rightPanel.add(discountAmountField);

    JLabel lblDue = new JLabel("Pay Due Amount:");
    lblDue.setBounds(20, 130, 120, 25);
    rightPanel.add(lblDue);
    payDueAmountField = new JTextField("50000");
    payDueAmountField.setEditable(false);
    payDueAmountField.setBounds(150, 130, 120, 25);
    rightPanel.add(payDueAmountField);

    // Payment Input
    JLabel lblPay = new JLabel("Enter Amount to Pay:");
    lblPay.setBounds(30, 220, 150, 25);
    premiumFrame.add(lblPay);
    PayField = new JTextField();
    PayField.setBounds(180, 220, 160, 25);
    premiumFrame.add(PayField);

    payButton = new JButton("Pay");
    payButton.setBounds(180, 250, 160, 30);
    premiumFrame.add(payButton);

    // BOTTOM PANEL (Action Buttons)
    JPanel bottomPanel = new JPanel(new GridLayout(2, 3, 10, 10));
    bottomPanel.setBounds(30, 290, 630, 100);
    premiumFrame.add(bottomPanel);

    activateMember = new JButton("Activate Membership");
    deactivateMember = new JButton("Deactivate Membership");
    RevertMember = new JButton("Revert Membership");
    MarkAttendence = new JButton("Mark Attendance");
    clearButton = new JButton("Clear");
    DisplayButton = new JButton("Display");

    bottomPanel.add(activateMember);
    bottomPanel.add(deactivateMember);
    bottomPanel.add(RevertMember);
    bottomPanel.add(MarkAttendence);
    bottomPanel.add(clearButton);
    bottomPanel.add(DisplayButton);
    
    // Add File Handling Buttons
    JButton saveToFileButton = new JButton("Save to File");
    saveToFileButton.setBounds(50, 550, 150, 30);
    
     saveToFileButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            // Create header format as specified
            String header = String.format("%-5s %-15s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s\n", 
                "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", 
                "Plan", "Price", "Attendance", "Loyalty Points", "Active Status", 
                "Full Payment", "Discount Amount", "Net Amount Paid");
            
            StringBuilder content = new StringBuilder();
            content.append(header);
            
            // Add each member's details
            for (GymMember m : member) {
                if (m instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember)m;
                    String line = String.format("%-5d %-15s %-15s %-15s %-15s %-25s %-20s %-10s %-10d %-10.1f %-15s %-10s %-15.2f %-15.2f\n",
                        pm.getId(), 
                        pm.getName(), 
                        pm.getLocation(), 
                        pm.getPhone(), 
                        pm.getEmail(),
                        pm.getMembershipStartDate(), 
                        "Premium",
                        "50000",
                        pm.getAttendance(),
                        pm.getLoyaltyPoints(),
                        pm.getStatus() ? "Active" : "Inactive",
                        "50000",
                        pm.getDiscountAmount(),
                        pm.getPaidAmount());
                    
                    content.append(line);
                }
            }
            
            // Write to file
            try (PrintWriter writer = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
                writer.write(content.toString());
                JOptionPane.showMessageDialog(premiumFrame, 
                    "Premium member details saved successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(premiumFrame, 
                    "Error saving file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(premiumFrame, 
                "Error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    premiumFrame.add(saveToFileButton);

    JButton readFromFileButton = new JButton("Read from File");
    readFromFileButton.setBounds(220, 550, 150, 30);
    readFromFileButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            JFrame fileFrame = new JFrame("Premium Member Details from File");
            fileFrame.setSize(1200, 600);
            fileFrame.setLayout(new BorderLayout());
            
            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            JScrollPane scrollPane = new JScrollPane(textArea);
            
            try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(premiumFrame, 
                    "File not found. Please save data first.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(premiumFrame, 
                    "Error reading file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            fileFrame.add(scrollPane, BorderLayout.CENTER);
            fileFrame.setLocationRelativeTo(premiumFrame);
            fileFrame.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(premiumFrame, 
                "Error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    premiumFrame.add(readFromFileButton);

    // Back button
    backButton = new JButton("Back");
    backButton.setBounds(550, 550, 150, 30);
    premiumFrame.add(backButton);
    premiumFrame.setVisible(true);

    // Event Listeners (updated to use memberId and memberName)
    activateMember.addActionListener(new ActionListener() {
     @Override
     public void actionPerformed(ActionEvent e) 
      {
        String idText = String.valueOf(memberId);
        String trainer = personalTrainerField.getText().trim();
        
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(premiumFrame, "Please enter member ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int id = Integer.parseInt(idText);
            
            // Check if member exists
            PremiumMember premiumMember = null;
            for (GymMember m : member) {
                if (m.getId() == id && m instanceof PremiumMember) {
                    premiumMember = (PremiumMember) m;
                    break;
                }
            }
            
            if (premiumMember == null) {
                // Get all required fields first
                // Create new premium member if doesn't exist
                premiumMember = new PremiumMember(id, memberName, "", "", "", "", "", "", trainer);
                member.add(premiumMember);
                
            }
            
            // Activate membership
            premiumMember.activateMembership();
            JOptionPane.showMessageDialog(premiumFrame, "Premium Membership activated.", 
                                         "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Update display
            paidAmountField.setText(String.valueOf(premiumMember.getPaidAmount()));
            payDueAmountField.setText(String.valueOf(50000 - premiumMember.getPaidAmount()));
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(premiumFrame, "Invalid ID format", "Error", JOptionPane.ERROR_MESSAGE);
        }
       }
    });
    
    
    deactivateMember.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        String idText = String.valueOf(memberId);
        
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(premiumFrame, "Please enter member ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int id = Integer.parseInt(idText);
            boolean found = false;
            
            for (GymMember m : member) {
                if (m.getId() == id && m instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) m;
                    pm.deactivateMembership();
                    JOptionPane.showMessageDialog(premiumFrame, "Membership deactivated", 
                                                 "Success", JOptionPane.INFORMATION_MESSAGE);
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(premiumFrame, "Member not found", 
                                             "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(premiumFrame, "Invalid ID format", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(premiumFrame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    
    RevertMember.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            for (GymMember m : member) {
                if (m.getId() == memberId && m instanceof PremiumMember) {
                    member.remove(m);
                    JOptionPane.showMessageDialog(premiumFrame, "Membership reverted to regular.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(premiumFrame, "No premium members found with ID: " + memberId);
        }
    });
    
    MarkAttendence.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        int id = memberId;
        String idText = String.valueOf(memberId);
        
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(premiumFrame, "Please enter member ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            
            boolean found = false;
            
            for (GymMember m : member) {
                if (m.getId() == id && m instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) m;
                    
                    if (pm.getStatus()) {
                        pm.markAttendance();
                        JOptionPane.showMessageDialog(premiumFrame, 
                            "Attendance marked for ID: " + id + 
                            "\nTotal attendance: " + pm.getAttendance() +
                            "\nLoyalty points: " + pm.getLoyaltyPoints(),
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(premiumFrame, 
                            "Cannot mark attendance. Membership is inactive.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(premiumFrame, 
                    "Premium member with ID " + id + " not found.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(premiumFrame, "Invalid ID format", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   });
    
    clearButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            personalTrainerField.setText("");
            PayField.setText("");
        }
    });
    
    DisplayButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            if (member.isEmpty()) {
                JOptionPane.showMessageDialog(premiumFrame, "No members to display.");
                return;
            }

            StringBuilder info = new StringBuilder();
            info.append("=== Premium Members ===\n");
        
            for (GymMember m : member) {
                if (m instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) m;
                    info.append("ID: ").append(pm.getId()).append("\n");
                    info.append("Name: ").append(pm.getName()).append("\n");
                    //info.append("Trainer: ").append(pm.getPersonalTrainer()).append("\n");
                    info.append("Paid: ").append(pm.getPaidAmount()).append("/50000\n");
                    info.append("Status: ").append(pm.getStatus() ? "Active" : "Inactive").append("\n");
                    info.append("-------------------\n");
                }
            }

            JTextArea textArea = new JTextArea(info.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(premiumFrame, scrollPane, "Premium Members", JOptionPane.INFORMATION_MESSAGE);
        }
    });
    
    backButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            regularGui(memberId, memberName);
            premiumFrame.setVisible(false);
        }
    });
    
    payButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String amountText = PayField.getText().trim();
        
            try {
                double amount = Double.parseDouble(amountText);
                for (GymMember m : member) {
                    if (m.getId() == memberId && m instanceof PremiumMember) {
                        PremiumMember pm = (PremiumMember) m;
                        String result = pm.payDueAmount(amount);
                        JOptionPane.showMessageDialog(premiumFrame, result);
                    
                        // Update display
                        paidAmountField.setText(String.valueOf(pm.getPaidAmount()));
                        payDueAmountField.setText(String.valueOf(50000 - pm.getPaidAmount()));
                        PayField.setText("");
                        return;
                    }
                }
                JOptionPane.showMessageDialog(premiumFrame, "Premium member with ID " + memberId + " not found.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(premiumFrame, "Please enter a valid amount.");
            }
        }
    });

  }

    
    public static void intro() {
        JFrame frame = new JFrame("Gym Management System");
        Font georgiaItalic = new Font("Georgia", Font.ITALIC, 20);

        //BUTTON
        JButton gymButton = new JButton("Enter");
        gymButton.setFont(georgiaItalic);
        gymButton.setBounds(190,510,200,40);
        frame.add(gymButton);
        gymButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) {
                MemberInfo();
            }
        });

        JLabel image = new JLabel(new ImageIcon("gg.jpg"));
        image.setBounds(0, 0,600,400);
        frame.add(image);
        
        JLabel Intro=new JLabel("WelCome to GYM ");
        Intro.setBounds(230,400,250,40);
        Intro.setFont(georgiaItalic);
        
        JLabel Intro2=new JLabel("Your Journey to Fitness Starts Here! ");
        Intro2.setBounds(160,430,390,40);
        Intro2.setFont(georgiaItalic);
        
        frame.add(Intro);
        frame.add(Intro2);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,600);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        intro();
    }
    
}


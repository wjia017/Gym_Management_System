
/**
 * @Description of GymMember:- (
 * The GymMember class is an abstract class representing a gym member.
 * This abstract class is served as a blueprint for all gym members, both regular and premium.
 * It encapsulates the common attributes and behaviors of members that all member shares.
 * This class is designed with key attributes like id, name, location, phone, email, gender, DOB, membershipStartDate, attendance, loyalty points, and active status.
 * This class has constructors , asseccor(getter) methods and many other methods that are common for its sub classes as well.
 * )
 *
 * @author (Lahana Lawaju)
 * @author university_Id (24046776)
 */
public abstract class GymMember
{
    //These are Protected Attributes which can be asseced by Subclasses
    protected int id;
    protected String name, location, phone, email, gender, DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    /*This is a Constructor to initialize GymMember Attributes */
    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate) 
    {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0; //To initialize attendence to Zero
        this.loyaltyPoints = 0.0; //To initialize loyalty points to Zero
        this.activeStatus = false; //To initialize default value of active status as fasle declaring membership is inactive as default.
    }
    
    //Adding Accessor methods i.e (Getter Methods) for each attribute 
    //This is a getter method to get/print the id of member
    public int getId() 
    {
        return this.id;
    }
    
    //This is a getter method to get/print the name of member
     public String getName() 
    {
        return this.name;
    }
    
    //This is a getter method to get/print the location of member
     public String getLocation() 
    {
        return this.location;
    }
    
    //This is a getter method to get/print the phone number of member
      public String getPhone() 
    {
        return this.phone;
    }
    
    //This is a getter method to get/print the email address of member
      public String getEmail() 
    {
        return this.email;
    }
    
    //This is a getter method to get/print the gender of member
      public String getGender() 
    {
        return this.gender;
    }
    
    //This is a getter method to get/print the DOB of member
      public String getDOB() 
    {
        return this.DOB;
    }
    
    //This is a getter method to get/print the membership start date of member
      public String getMembershipStartDate() 
    {
        return this.membershipStartDate;
    }
    
    //This is a getter method to get/print the attendence of member
      public int getAttendance() 
    {
        return this.attendance;
    }
    
    //This is a getter method to get/print the loyalty points of member
    public double getLoyaltyPoints() 
    {
        return this.loyaltyPoints;
    }
    
    //This is a getter method to get/print the status of member
      public boolean getStatus() 
    {
        return this.activeStatus;
    }
    
    //This is a Abstract method that should be implemented by Subclasses to mark the attendence. 
    public abstract void markAttendance();//abstract method doesnot have body and is compulsory to be implemented by sub classes
    
    
    //This is a Method to activate the membership 
    public void activateMembership() {
        this.activeStatus = true; //when this method is called the active status is set to true 
    }
    
    //This is a Method to deactivate membership only if it is currently active 
    public void deactivateMembership() {
        if (this.activeStatus) {
            this.activeStatus = false; //when this method is called if active status is true it is set to false 
        }
    }
    
    
    //This is a Method to reset the member status i.e: Sets activeStatus to false ,attendence to 0 and loyalty points to 0.  
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
    }
    
    //I have created displayInfo method to Display the details of members 
    public void displayInfo() {
        System.out.println("Member ID: " + id);
        System.out.println("Name: "+name);
        System.out.println("Location: "+location);
        System.out.println("Phone: "+ phone);
        System.out.println("Email: "+email);
        System.out.println("Gender: "+gender);
        System.out.println("Date of Birth: "+DOB);
        System.out.println("Membership Start Date: "+membershipStartDate);
        System.out.println("Attendence: "+attendance);
        System.out.println("Loyalty Points: "+loyaltyPoints);
        System.out.println("Active Status: "+ (activeStatus? "Active" :"Inactive"));// Using ternary operator to display Status of members
        
    }
    
}

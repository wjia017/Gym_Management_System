
/**
 * Description of RegularMember :- (
 * The RegularMember class is a concrete subclass of the abstract GymMember class.
 * It represents a gym member who has a regular membership, with specific attributes and behaviors distinct from other types of members.
 * The key attributes of RegularMember define the membership plan, attendance, eligibility for upgrades, and the reason for removal. 
 * )
 *  
 * @author (Lahana Lawaju)
 * @author university_Id (24046776)
 */
public class RegularMember extends GymMember
{
    //This is Private attributes Specific to regularMember 
    private final int attendanceLimit;
    private boolean isELigibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    //This is a Constructor for regular class to initialize the attributes 
    public RegularMember(int id, String name, String location, String phone , String email, String gender,String DOB, String membershipStartDate, String referralSource){
        super(id,name,location,phone,email,gender,DOB,membershipStartDate);
        this.attendanceLimit=30; // the limit of attendence is set to the attribute
        this.referralSource =referralSource;
        this.isELigibleForUpgrade= false;
        this.plan="basic"; // this is the default plan for regular members
        this.price=6500; // this is the default price for regular members
        this.removalReason="";
        
    }
    
    //Accessor methods (getter methods) 
    //This is a getter method to get Attendence limit 
    public int getAttendanceLimit(){
        return attendanceLimit;
    }
     
    //This is agetter method to get and check is member eligible for upgrade 
    public boolean getIsEligibleForUpgrade(){
        return isELigibleForUpgrade;
        
    }
    
    //This is a getter method to get removal reason  
    public String getRemovalReason(){
        return removalReason;
        
    }
    
    //This is a getter method to get referral source 
    public String getReferralSource(){
        return referralSource;
        
    }
    
    //This is a getter method to get the plan 
    public String getPlan(){
        return plan;
    }
    
    //This is a getter method to get the price 
    public double getPrice(){
        return price;
    }
    
    //Here I have Implemented the asbtract method markAttendence from parent class (GymMember) 
    @Override 
    public void markAttendance(){
        attendance++; //this is to increase the attendence by one each time when the method is invoked  
        loyaltyPoints +=5; //This is to increase loyalty points by 5
        if(attendance>=attendanceLimit){
            isELigibleForUpgrade=true;
        }
         
        
    }
    
    //This is a method to return the price of given plan
    public double getPlanPrice(String plan){
        switch(plan) // implementing the switch case for returning the price of dedicated plans
        {
            case "basic":return 6500;
            case "standard": return 12500;
            case "delux": return 18500;
            default: return -1;
            
        }
    }
    
    //This is a method to upgrade the membership plan
    public String upgradePlan(String plan){
        // for members who are not eligible for upgrade
        if(!isELigibleForUpgrade){ 
            return "Member is not eligible for an upgrade of plan.";
        }
        
        // for implementing invalid plans
        double  price=getPlanPrice(plan);
        if(price==-1){
            return "Invalid plan selected"; 
        }
        
        // for implementing the valid plans
        if(plan.equalsIgnoreCase(plan)){
            return "you are already subscribed to this plan.";
        }
        
        this.plan=plan;
        this.price=price;
        return "Plan is upgraded successfully.";
    }
    
    //this is a method to revert the membership
    public void revertRegularMember(String removalReason){
        resetMember();
        this.isELigibleForUpgrade=false;
        this.plan="basic";
        this.price=6500;
        this.removalReason=removalReason;
        
    }
    
    //This is method that Displays the member details including additional attributes.
    @Override 
    public void displayInfo(){
        System.out.println("=== Regular Member Details ===");
        super.displayInfo(); //This is to display common details from superclass
        System.out.println("Plan: "+plan);
        System.out.println("Price: "+price);
        if(!removalReason.isEmpty()){
            System.out.println("Removal reaseon: "+removalReason);
        }
    }
}

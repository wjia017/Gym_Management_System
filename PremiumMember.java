/**
 * Description of class PremiumMember:- (
 * The PremiumMember class is a specialized subclass of GymMember that manages attributes and behaviors specific to premium gym members.
 * It includes functionality for handling payments, assigning personal trainers, calculating discounts for full payment, tracking attendance, and providing methods to reset membership details.
 * )
 *
 * @author (Lahana Lawaju)
 * @author university_Id (24046776)
 */
public class PremiumMember extends GymMember
{ 
    //These are Private attributes Specific for premiumMember 
    private final double premiumCharge; //final charge for premium membership.
    private String personalTrainer; //assigned personal trainer
    private boolean isFullPayment; // indicates the full payment status
    private double paidAmount; //amount paid by memeber
    private double discountAmount; // discount applied if full payment is made
    
    /*This is a Constructor for Premium class to initialize the attributes */
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer)
    {
        super(id,name,location,phone,email,gender,DOB,membershipStartDate);
        this.premiumCharge=50000; // premium charge is set/initialized yo 50000
        this.paidAmount=0; // paid amount is set to 0
        this.isFullPayment= false; //isFullPayment is set to false
        this.discountAmount=0; // discountAmount is set to 0
        this.personalTrainer=personalTrainer;  //assigned the attribute personal trainer the value of parameter personalTrainer
        
        
    }
    
    //Accessor methods (getter methods) 
    //This is a getter method to get paid amt 
    public double getPaidAmount(){
        return paidAmount;
    }
    
    //This is a getter method to get paid amt 
    public double getDiscountAmount(){
        return discountAmount;
    }
    
     //This is a getter method to get personal trainer 
    public String getPersonalTtrainer(){
        return personalTrainer;
    }
    
    //This is the Method to make payment for the rpemium membership
    public String payDueAmount(double paidAmount){
        if(isFullPayment==true){
            return "Payment is already Completed.";
        }
        double totalPaidAmount =  0;
        this.paidAmount += paidAmount;
        if(this.paidAmount >premiumCharge){
            this.paidAmount-= paidAmount; //to revert the last payment if it exceeds the charge
            return "Total payment exceeds the premium charge.";
        }
        
        if(isFullPayment=this.paidAmount ==premiumCharge)  // to check if the full payment is completed or not
            {
               System.out.println("The payment is completed"); 
            }
            
        double remainingAmount=premiumCharge - paidAmount;
        return "Payment Successful. remaining amount: "+remainingAmount;
        
    }
    
    //This is a method to calculate discount based on the payment completion
    public String calculateDiscount(){
        if(isFullPayment){
            discountAmount= 0.1 * premiumCharge; //10% disocunt is applied if fully paid
            return "Discount Applied: "+discountAmount;
            
        }
        return "Discount is not available as payment is not completed";
    }
    
    //This is a Method to reset details of premium members
    public void revertPremiumMember(){
        resetMember();  //superclass method is called for reseting the basic details 
        personalTrainer=""; //to reseting the personal trainer
        isFullPayment=false; //to reset payment status to false
        paidAmount=0; //toreset the amount paid to 0
        discountAmount=0; //to reset the discount amount to 0
        
        
    }
    
    //Implementing the asbtract method markAttendence from parent class (GymMember) 
    @Override
    public void markAttendance(){
        attendance++; //This is to increase the attendence by one each time when the method is invoked  
        loyaltyPoints +=10; //this is to increase loyalty points by 10
        
    }
    
    //This is the Method to display premium member details including additinal attributes
    @Override
    public void displayInfo(){
        System.out.println("=== Premium Member Details ===");
        super.displayInfo(); //This is to display common details from superclass
        System.out.println("Personal Trainer: "+personalTrainer);
        System.out.println("Paid Amount: "+paidAmount);
        System.out.println("Is Full Payment Done: "+(isFullPayment?"yes" :"No"));
        double remainingAmount = premiumCharge-paidAmount;  // initializing the remainingAmount for knowning the remaining amount of the membership plan price
        System.out.println("Remaining Amount: "+remainingAmount); 
        if(isFullPayment){
            System.out.println("Discount Amount: "+discountAmount);
        }
    }
    
}

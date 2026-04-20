//Name of Program:Mobile
//This line declares a class named Mobile that inherits from the Gadget class, 
//meaning it reuses its properties and methods.
public class Mobile extends Gadget
{
    //A private variable creditMinutes is declared to store the available call credit in minutes.
    private int creditMinutes; 
    
    //Constructor
    //This constructor is used to create a new Mobile object with all necessary attributes.
    public Mobile(String model, double price, int weight, String size, int creditMinutes)
    {
        //Calls the constructor of the parent Gadget class to initialise model, price, weight, and size.
        super(model, price, weight, size);
        //Initialises the mobile-specific attribute creditMinutes.
        this.creditMinutes = creditMinutes;
    }
    
    //Getter Method
    //This method returns the remaining call credit.
    public int getCreditMinutes(){
        return creditMinutes;
      
    }
    
    //addCredit Method
    //This method is used to add more call credit to the mobile.
    public void addCredit(int minutes){
        //Checks that the number of minutes is positive.
        if(minutes > 0){
            //Adds the given minutes to the existing credit.
            creditMinutes = creditMinutes + minutes;
        }else {
            //Displays an error message in the console.
            System.out.println("Please enter a positive amount");
        }
        
    }
    
    //makeCall Method
    //This method simulates making a phone call and returns a message describing the result.
    public String makeCall(String phoneNumber,int callDurationMinutes)
    {
        if(callDurationMinutes <= 0){//
            //Returns an error message if the duration is invalid.
            return "Call duration must be positive";
            
        }
        
        //Checks if there is enough credit to make the call.
        if(callDurationMinutes <= creditMinutes){
            //Deducts the call duration from the available credit
            creditMinutes = creditMinutes - callDurationMinutes;
            //Returns a confirmation message for a successful call.
            return "Calling "+ phoneNumber+" for "+callDurationMinutes + " minutes";
        }else{
            //Returns an error message.
            return "Insufficient credit to make a call";
        }
    }
    
    //toString Method
    //Indicates that this method overrides the parent class method
    @Override 
    public String toString() 
    {      
        //Creates a formatted string including model, price, and remaining credit.
        return "Mobile{model='" + getModel() + "', price=£" + getPrice() + ", creditMinutes=" + creditMinutes + "}";
    }
    
    //display Method
    //Indicates that this method overrides the display() method from the parent class.
    @Override
    //This method prints mobile details to the console.
    public void display() {
        //Calls the parent class method to print basic gadget information.
        super.display();
        //Prints the remaining call credit.
        System.out.print("Remaining call credit: " + creditMinutes + " minutes");
            
    }
}

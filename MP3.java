//Name of Program:MP3
//It declares a class named MP3 that inherits from the Gadget class, 
//meaning it reuses its properties and methods.
public class MP3 extends Gadget
{
    //A private variable availableMemory is declared to store 
    //the amount of free memory on the MP3 player in megabytes.
    private int availableMemory; 
    
    //This constructor is used to create a new MP3 object with all required attributes.
    public MP3(String model, double price, int weight, String size, int availableMemory)
    {
        //Calls the constructor of the parent Gadget class to initialise model, price, weight, and size.
        super(model, price, weight, size);
        //Initialises the MP3-specific attribute availableMemory.
        this.availableMemory = availableMemory;
    }
    
    //Getter Method
    //This method returns the available memory of the MP3 player.
    public int getAvailableMemory(){
        //Returns the value of availableMemory.
        return availableMemory;
      
    }
    
    //downloadMusic Method
    //This method simulates downloading music and returns a message describing the result.
    public String downloadMusic(int memoryUsed){
        //Checks if the requested memory size is valid.
        if(memoryUsed <= 0){
            //Returns an error message if the value is invalid.
            return "Memory value must be positive";
        }
        
        //Checks if there is enough available memory.
        if(memoryUsed <= availableMemory){
            //Reduces the available memory by the amount used.
            availableMemory = availableMemory - memoryUsed;
            //Returns a success message including remaining memory.
            return "Music downloaded successfully. Remaining memory: " + availableMemory + " MB";
        }else {
            //If there is not enough memory, returns an error message.
            return "Not enough available memory to download music. Available memory: " + availableMemory + " MB";
        }
    }
    
    //deleteMusic Method
    //This method is used to free memory by deleting music.
    public void deleteMusic(int memoryFreed)
    {
        //Checks if the input value is positive.
        if(memoryFreed >0){
            //Adds the freed memory back to the available memory.
            availableMemory =availableMemory + memoryFreed;
        }else{
            //If the input is invalid, displays an error message in the console.
            System.out.println("Please enter a positive memory value");
        }
    }
    
    //toString Method
    //Indicates that this method overrides the default toString() method.
    @Override
    //Returns a string representation of the MP3 object.
    public String toString() 
    {
        //Creates a formatted string with model, price, and available memory.
        return "MP3{model='" + getModel() +"', price=£" + getPrice() +", availableMemory=" + availableMemory + " MB}";
    }
    
    //display Method
    //Indicates that this method overrides the parent class method.
    @Override
    //This method prints MP3 details to the console.
    public void display() {
        //Calls the parent Gadget method to display basic information.
        super.display();
        //Prints the available memory.
        System.out.println("Available memory: " + availableMemory + " MB");
            
    }

}

   
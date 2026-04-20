//Name of Program:Gadget 
//It declares a public class named Gadget, which represents a general gadget object.
public class Gadget
{
  private String model;//A private variable model is declared to store the name or model of the gadget.
  private double price;//A private variable price is declared to store the cost of the gadget.
  private int weight;//A private variable weight is declared to store the weight of the gadget in grams.
  private String size;//A private variable size is declared to store the size description of the gadget.
  
  //This line defines a constructor that is used to create a new Gadget object with initial values.
  public Gadget(String model, double price, int weight, String size)
  {
      //Assigns the value of the parameter model to the class variable model.
      this.model = model;
      //Assigns the value of the parameter price to the class variable price.
      this.price = price;
      //Assigns the value of the parameter weight to the class variable weight.
      this.weight = weight;
      //Assigns the value of the parameter size to the class variable size.
      this.size = size;
  }
  //Getter Methods
  //This method returns the model of the gadget.
  public String getModel()
  {
      //Returns the value of the model variable.
      return model;
      
  }
  
  public double getPrice()
  {
      return price;
      
  }
  
  public String getSize()
  {
      return size;
      
  }
  
  public int getWeight()
  {
      return weight;
      
  }
  
  //toString Method
  //The method overrides the default toString() method from the Object class.
  @Override 
  //This method returns a string representation of the gadget object.
  public String toString() {
      return "Gadget{model='" + model +"', price=£" + price +", weight=" + weight + "g" +", size='" + size + "'}";
  }

  //Display Method
  //This method prints the gadget details to the console.
  public void display()
  {
      System.out.print("Model: " +model);
      System.out.println("Price: £" +price);
      System.out.println("Weight: " +weight+" g");
      System.out.println("Size: " +size);
  }
  
}



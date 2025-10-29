public class Plot{
   private String id;
   private PlotType type;
   private double price;
   private boolean available;
   private String shape;
   private double length;
   private double width;
   private double area;

   public Plot(String id, PlotType type, double price, boolean available, String shape, double length, double width, double area) {
   this.id = id;
   this.type = type;
   this.price = type.getBasePrice();
   this.available = true;
   this.shape = shape.toUpperCase();
   this.length = length;
   this.width = width;
   this.area = calcArea();
    }

  private double calcArea() {
    switch (shape) {
       case "RECTANGLE":
          return length * width;
       
       case "TRAPEZOID":
          return ((length + width)/2) * length;

       case "L_SHAPE":
          return (length * width) * 0.75;
       
       default:
         return 0;
  }
   }
  
  public boolean book() {
     if (! available) {
       System.out.println("Plot " + id + " is already booked.");
       return false;
  }
  available = false;
   System.out.println("Plot " + id + " successfully booked.");
       return true;

    }

 public boolean cancelBooking () {
    if (available) {
      System.out.println ("Plot " + id + " was not booked.");
      return false;
}
 available = true;
 System.out.println ("Plot " + id + " is cancelled.");
      return true;
   }

  public void printSummary () {
     System.out.println("Plot ID: " + id);
     System.out.println("Type: " + type);
     System.out.println("Shape: " + shape);
     System.out.println("Area: " + area + " su");
     System.out.println("Price: " + price + " PKR");
     System.out.println("Available: " + (available ? "Yes" : "No"));
     System.out.println("--------------------------------");
  }
}
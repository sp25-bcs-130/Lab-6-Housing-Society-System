public class PlotDemo {
   public static void main (String [] args) {
      Plot p1 = new Plot ("3-007", PlotType.RES_5_MARLA, 4000000, true, "RECTANGLE", 20.0, 40.0, 800.0);
      p1.printSummary();
      p1.book();
      p1.printSummary();
      p1.cancelBooking();
      p1.printSummary();
   }
}


// String id; PlotType type double price boolean available String shape //double length double width double area
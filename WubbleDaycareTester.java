public class WubbleDaycareTester {
   public static void main(String[] args) {
      Wubble w1 = new Wubble("Gerald", 22, "Grouchy", 18.6);
      WubbleDaycare baseDaycare = new WubbleDaycare();
      WubbleDaycare daycare1 = new WubbleDaycare("Bubble Wubble", 20, true, 100.0, 500.0, 30);
      WubbleDaycare daycare2 = new WubbleDaycare("Wibbly Wobbly", 1000.0);
      
      
      System.out.println(w1);
      System.out.println(baseDaycare);
      System.out.println(daycare1);
      System.out.println(daycare2);
   }

}
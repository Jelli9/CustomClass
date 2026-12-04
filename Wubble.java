public class Wubble {

   private int age;
   private String name;
   private String personality;
   private double weight;
   
   public Wubble(String name, int age, String personality, double weight) {
      this.age = age;
      this.name = name;
      this.personality = personality;
      this.weight = weight;
   }
   
   public void birthday() {
      age++;
   }
   
   public String toString() {
      return name + ": " + age + ", " + personality + ", " + weight;
   }
}
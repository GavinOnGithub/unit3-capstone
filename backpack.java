public class backpack {

   private int returnAddress;
   private int numberOfSnacks;
   private String typeOfLunch;
   private String snackName;
   private notebook notebook;
   private boolean isFull;
   
   public backpack() {
      returnAddress = 2146;
      numberOfSnacks = 1;
      typeOfLunch = "sandwhich";
      snackName = "cheezit";
      isFull = false;
      
   }
   
   public backpack(int returnAddress, int numberOfSnacks, String typeOfLunch, String snackName, boolean isFull) {
      this.returnAddress = returnAddress;
      this.numberOfSnacks = numberOfSnacks;
      this.typeOfLunch = typeOfLunch;
      this.snackName = snackName;
      this.isFull = isFull;
   }
   
   
   
   public static void main(String[] args) {
    
   }
}
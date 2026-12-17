public class backpack {

   private int returnAddress;
   private int numberOfSnacks;
   private String typeOfLunch;
   private String snackName;
   //private notebook notebook;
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
   
   public void buyLaptop(boolean isFull) {
      isFull = true;
   }
   
   public int getAddress() {
      return returnAddress;
   }
   
   public int getSnacks() {
      return numberOfSnacks;
   }
   
   public boolean getFull() {
      return isFull;
   }
   
   public String getLunch() {
      return typeOfLunch;
   }
   
   public String snackName() {
      return snackName;
   }
   
   public void setAddress(int returnAddress) {
      this.returnAddress = returnAddress;
   }
   
   public void setSnacks(int numberOfSnacks) {
      this.numberOfSnacks = numberOfSnacks;
   }
   
   public void setFull(boolean isFull) {
      this.isFull = isFull;
   }
   
   public void setLunch(String typeOfLunch) {
      this.typeOfLunch = typeOfLunch;
   }
   
   public void setSnackName(String snackName) {
      this.snackName = snackName;
   }
}
import java.util.ArrayList;

public class Player {
   private ArrayList<Item> inventory;
   private String playerName;
   private int health;
   private int currentX;
   private int currentY;


   public Player(int health, String playerName, int startingX, int startingY) {
      // set the health and playerName to the passed parameters
      this.health = health;
      this.playerName = playerName;      
      
      // TODO: create the empty Inventory
     this.inventory = new ArrayList<>();
      
      // TODO: set the startingX and Y of the player
      this.currentX = startingX;
      this.currentY = startingY;
   }
   public void setCurrentX(int x1) {
      this.currentX = x1;
      System.out.println("m");
   
   }
   public void setCurrentY(int y1) {
      this.currentY = y1;
      System.out.println("m");
   
   }
   public int getCurrentY() {
      return this.currentY;
   }
   public int getCurrentX() {
      return this.currentX;
   }
      

   public void addItemToInventory(Item item) {
      // TODO: add an item to inventory
      inventory.add(item);
   }
   
   public Item removeItemFromInventory(Item item) {
      // TODO: remove an item to inventory. Return the Item so it can returned to the Room that it is in
      for (int i=0; i < inventory.size(); i++) {
         if (item == inventory.get(i)) {
            inventory.remove(i);
            i += 100000;
            return item;
         }
      }
      return null;
      // find way to return item to room
   }
   
   
   public boolean hasItem(String itemName) {
      for (int i = 0; i < inventory.size(); i++) {
        if (inventory.get(i).getItemType().equals(itemName)){
            return true;
        }
      }
      return false;
   }
   
   
   public String look(Map map) {
      // TODO: This method will take the player's current X and Y, and return the contents of the room
      // they are in with a descriptive String
      // HINT: Use map.getRoom(currentX, currentY) and call toString()
      return map.getRoom(currentX, currentY).toString();
   }
   public void moveTo(int x, int y) {
      // TODO: Update the Player's currentX and currentY values.
      this.currentX = x;
      this.currentY = y;
   }
   
   public Room getRoom(Map map) {
      // TODO: return the room object that the player is currently in, given the Map that was passed
      return map.getRoom(currentX, currentY);
   }
   public ArrayList<Item> getInventory() {
      return inventory;
   }
}
import java.util.ArrayList;

public class Room {
   private ArrayList<Item> itemsInRoom;
   private ArrayList<Monster> monstersInRoom;
   private final int maxNumberOfMonsters = 2;
   private final int maxNumberOfItems = 2;
   
   public Room() {
      // TODO: Generate a random number of monsters and items between 1 and max (inclusive)
      int itemAMU = 1 + (int) (Math.random() * maxNumberOfMonsters);
      int monsterAMU = 1 + (int) (Math.random() * maxNumberOfMonsters);
      
      // TODO: Create the ArrayLists to hold the Items and Monsters in the Room and populate them with Monsters and Items
      monstersInRoom = new ArrayList<Monster>();
      itemsInRoom = new ArrayList<Item>();
      for (int i = 0; i < itemAMU; i++) {
         itemsInRoom.add(new Item());
      }
      for (int i = 0; i < itemAMU; i++) {
         monstersInRoom.add(new Monster());
      }

      
   }
   public ArrayList<Item> getItems() {
      return itemsInRoom;
   }
 
   public ArrayList<Monster> getMonsters() {
      return monstersInRoom;
   }
   
   public String toString() {
      String returnString = "Items in room: ";

      // TODO: build a returnString that nicely formats the Monsters and Items in the Room
      // HINT: Use a for-each loop to go through the ArrayLists
      int a = itemsInRoom.size();
      for (int i = 0; i < a; i++) {
         returnString += " " + itemsInRoom.get(i);
      }
      int b = monstersInRoom.size();
      returnString += "Monsters in room: ";
      for (int i = 0; i < b; i++) {
         returnString += " " + monstersInRoom.get(i);
      }
      return returnString;
   }

   }
import java.util.Scanner;

public class Game {   
   public static void main(String[] args) {
      boolean exitGame = false;
      Game game = new Game();
      Map map = new Map(5, 6); 
      // checkpoint2
      System.out.println(map.getRoom(0, 0)); 
      System.out.println(map.getRoom(2, 3));      
      Scanner scanner = new Scanner(System.in);
      
      // TODO: Create a Map which populates each element of the grid with a Room
      // that contains a random assortment of Monsters and Items
      //checkpoint 1
      Room room = new Room(); 
      System.out.println(room);
      // checkpoint 3
      Player p = new Player(100, "Hero", 0, 0); 
      System.out.println(p.look(map)); 
      p.moveTo(1, 2); 
      System.out.println(p.look(map));
      
      // TODO: Create a Player at a random location in the Map
      // HINT: Generate random row/column values using Math.random()
      // and pass them into the Player constructor
            
      while (exitGame != true) {
            System.out.print("Enter command: ");
            String input = scanner.nextLine().toUpperCase();
                        
            if (input.equals("EXIT")) {
                System.out.println("Exiting game. Goodbye!");
                exitGame = true;
            }
            else if (input.equals("LOOK") || input.equals("SEARCH")) {
               System.out.println(p.look(map));
               
            }
            else if (input.equals("TAKE")) {
               if (map.getRoom(p.getCurrentX(), p.getCurrentY()).getItems().size() > 0) {
                  p.addItemToInventory(map.getRoom(p.getCurrentX(), p.getCurrentY()).getItems().get(0));
                  map.getRoom(p.getCurrentX(), p.getCurrentY()).getItems().remove(0);
                  System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY()));
                  System.out.println(p.hasItem("Rusty Sword"));
               }
               else {
                  System.out.println("clawing empty air man");
                  System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY()));
               
               }
            }
            else if (input.equals("DROP")) {
               if (!p.getInventory().isEmpty()) {
                  map.getRoom(p.getCurrentX(), p.getCurrentY()).getItems().add(p.removeItemFromInventory(p.getInventory().get(0)));                        
                  System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY()));
               }
               else {
                  System.out.println("thou hasnt null to give");
                  System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY()));
               
               }

               
               
            }
            // TODO: get the player movement working correctly. It should NOT let the player
            // move beyond the boundaries of the map, and provide the user with descriptions
            // of what is happening. You'll have to change the if/else/if statements here to 
            // do this.
            
            // In order to move do not type seperately Type "MOVE UP" into command prompt, seperate command call
            // -- will crash if not typed conjuctiveely "MOVE UP" good move then up BAD
            else if (input.startsWith("MOVE")) {
               String direction = input.substring(5).trim();
               if (direction.equals("UP")) {
                   if (p.getCurrentY() + 1 >= map.getNumColumns()) {
                     System.out.println("out of range bub, still in same spot");
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                   }
                   else {
                     p.moveTo(p.getCurrentX(), p.getCurrentY() + 1);
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                     }
                  
               } 
               else if (direction.equals("DOWN")) {
                  if (p.getCurrentY() - 1 < 0) {
                     System.out.println("out of range bub, still in same spot");
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                   }
                  else {
                     p.moveTo(p.getCurrentX(), p.getCurrentY() - 1);
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                     }
               } 
               else if (direction.equals("LEFT")) {
                  if ((p.getCurrentX() - 1) < 0) {
                     System.out.println("out of range bub, still in same spot");
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                  }   
                  else { 
                     p.moveTo(p.getCurrentX() - 1, p.getCurrentY());
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                     }
               } 
               else if (direction.equals("RIGHT")) {
                  if (p.getCurrentX() + 1 >= map.getNumRows()) {
                     System.out.println("out of range bub, still in same spot");
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                   }
                  else {
                     p.moveTo(p.getCurrentX() + 1, p.getCurrentY());
                     System.out.println("cords: " + p.getCurrentX() + ", " + p.getCurrentY());
                     System.out.println(map.getRoom(p.getCurrentX(), p.getCurrentY())); 
                     }
               } 
               else {
                  System.out.println("You're trying to move in an invalid direction. Please choose UP, DOWN, LEFT or RIGHT");
               }
            }
         // TODO: display a message to the user telling them their current coordinates every time they move
       }
   }
}
public class Map {

   private Room[][] roomGrid;
   private int columns;
   private int rows;
   
   public int getNumRows() {
      // TODO: return the number of rows in roomGrid
      return roomGrid.length;
   }
   public int getNumColumns() {
      // TODO: return the number of columns in roomGrid
      return roomGrid[0].length;
   
   }
   public Map(int rows, int columns) {
      // TODO: initalize the Map by creating the 2D array
      this.rows = rows;
      this.columns = columns;
      roomGrid = new Room[rows][columns];
      // and then calling populateMap which will build all of the Rooms]
      this.populateMap();
   }
   public void populateMap() {
      // TODO: populate the map with a bunch of Rooms with random numbers of monsters and items
      // Hint: Use nested for loops to fill every row and column
      for (int i = 0; i < rows; i++) {
         for (int j = 0; j < columns; j++) {
            roomGrid[i][j] = new Room();
         }
      }
      // Another Hint: use the Room constructor to populate the Monsters and Items
   }
   public Room getRoom(int row, int column) {
      // TODO: return the Room that is at the row and column that are passed
      return roomGrid[row][column];
   }
   
   public Room getRandomRoom() {
      // TODO: This method will simply return a random room in the Map so that you can 
      // give the player a random starting point.
      int countr = 0;
      int countc = 0;
      for (int i = 0; i < roomGrid.length; i++) {
         countr++;

      }
      for (int j = 0; j < roomGrid[0].length; j++) {
            countc++;
      }
      int a = 0 + (int) (Math.random() * countr);
      int b =  (int) (Math.random() * countc );
      return roomGrid[a][b];
   }
   public int getRows() {
      return rows;
   }
 
   public int getColumns() {
      return columns;
   }
}
  
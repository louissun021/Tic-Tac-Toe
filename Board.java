/**
* The Board program define an object representing a tic-tac-toe board.
* github username: louissun021
* @author Luyi Sun
* @version Java 11/VSCode
* @since 2025-04-12
*/


public class Board {
  
   private String[][] board;


   /**
    * Board is a constructor to initialize the gameboard to hold values 1 to 9
    */
   public Board() {
       board = new String[3][3];
       int count = 1;
       for (int r = 0; r < 3; r++) {
           for (int c = 0; c < 3; c++) {
               board[r][c] = Integer.toString(count++);
           }
       }
   }
  
   /**
    * Display the current game board
    */
   public void printBoard() {
       System.out.println();
       for (int r = 0; r < board.length; r++) {
           for (int c = 0; c < board[r].length; c++) {
               System.out.print(board[r][c] + "\t");
           }
           System.out.println();
       }
       System.out.println();
   }
  
   /**
    * Places play (either X or O at the numbered position passed in)
    *
    * @param pos   the board position
    * @param play  X or O
    */
   public void changePosition(String pos, String play) {
       int userInput = Integer.parseInt(pos);//converts to integer
       int row = (userInput - 1) / 3;
       int col = (userInput - 1) % 3;
       board[row][col] = play;
   }
  
   /**
    * Determine if there is a win in the board (or a draw if the board is full with no winners)
    *
    * @return true if the game has been won by a player or ended in a draw
    */
   public boolean checkWin() {
       boolean win = false;
       //check row
       for (int r = 0; r < 3; r++) {
           if (board[r][0].equals(board[r][1]) && board[r][1].equals(board[r][2])) {
               if (board[r][0].equals("X") || board[r][0].equals("O")) {
                   System.out.println("Player " + board[r][0] + " wins");
                   win = true;
               }
           }
       }
      
       // Check column
       if (!win) {
           for (int r = 0; r < 3; r++) {
               if (board[0][r].equals(board[1][r]) && board[1][r].equals(board[2][r])) {
                   if (board[0][r].equals("X") || board[0][r].equals("O")) {
                       System.out.println("Player " + board[0][r] + " wins");
                       win = true;
                       break;
                   }
               }
           }
       }
      
       // Check the diagonal
       if (!win) {
           if (board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2])) {
               if (board[0][0].equals("X") || board[0][0].equals("O")) {
                   System.out.println("Player " + board[0][0] + " wins");
                   win = true;
               }
           }
       }
      
       // Check the diagonal
       if (!win) {
           if (board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0])) {
               if (board[0][2].equals("X") || board[0][2].equals("O")) {
                   System.out.println("Player " + board[0][2] + " wins");
                   win = true;
               }
           }
       }
      
       // Check for a draw
       if (!win) {
           boolean draw = true;
           for (int r = 0; r < 3; r++) {
               for (int c = 0; c < 3; c++) {
                   if (!board[r][c].equals("X") && !board[r][c].equals("O")) {
                       draw = false;
                       break;
                   }
               }
               if (!draw) {
                   break;
               }
           }
           if (draw) {
               System.out.println("A draw.");
               win = true;
           }
       }
      
       return win;
   }
  
   /**
    * This method used to determine if the position (space #) passed in is valid.
    *
    * @param pos  the board position
    * @return true if the move is valid
    */
   public boolean checkSpace(String pos) {
       boolean valid;
      
       // check if the input has exactly one character
       if (pos.length() != 1) {
           valid = false;
       } else {
           char ch = pos.charAt(0);
          
           // Check an integer value, 1-9
           if (ch >= '1' && ch <= '9') {
               // convert ch to integer
               int userInput = ((int) ch) - ((int) '0');// 0 is 48
               int row = (userInput - 1) / 3;
               int col = (userInput - 1) % 3;
              
               valid = board[row][col].equals(pos);
           } else {
               valid = false;
           }
       }
      
       return valid;
   }


}



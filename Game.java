import java.util.Scanner;
/**
 * The Game program simulates the game of tic-tac-toe, using an instance of the Board class.  
 * @author Luyi Sun
 * @version Java 11/VSCode
 * @since 2025-04-12
 * github username: louissun021
 */
 
public class Game {
    
    public static void main(String[] args) {
        Board board = new Board();
        Scanner s = new Scanner(System.in);
        String currentPlayer = "O"; // starts with player O
        boolean gameOver = false;
        
        while (!gameOver) {
            board.printBoard();
            String move = playerMove(s, board, currentPlayer);
            
            //updates board
            board.changePosition(move, currentPlayer);
            
            //win or draw
            if (board.checkWin()) {
                board.printBoard();
                gameOver = true;
                break;
            }
            
            // switch the current player after one move
            if (currentPlayer.equals("O")) {
                currentPlayer = "X";
            } else {
                currentPlayer = "O";
            }
        }
        
        s.close();
    }
    
    /**
     * This method prompts the current player to enter a move.
     * @param s  read user input
     * @param board  the game board
     * @param currentPlayer X or O
     * @return move string
     */
    private static String playerMove(Scanner s, Board board, String currentPlayer) { // only accessible in game class
        System.out.print("player " + currentPlayer + " enter your move from 1 to 9: ");
        String move = s.nextLine();
        
      //input validation
        while (!board.checkSpace(move)) {
            System.out.println("Invalid. Enter again. ");
            System.out.print("player " + currentPlayer + "enter your move from 1 to 9): ");
            move = s.nextLine();
        }
        
        return move;
    }
}
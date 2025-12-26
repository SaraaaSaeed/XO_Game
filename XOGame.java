import java.util.Scanner;

public class XOGame {

    static char[][] board = new char[3][3];
    static char currentPlayer;

    static void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }
    static void displayBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2)
                System.out.println("---------");
        }

    }
    static void changeTurn() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    static boolean placeSymbol(int r, int c) {
        if (r < 0 || r > 2 || c < 0 || c > 2)
            return false;
        if (board[r][c] != ' ')
            return false;
        board[r][c] = currentPlayer;
        return true;
    }
    static boolean hasWinner() {
        for (int i = 0; i < 3; i++)
            if ((board[i][0]==currentPlayer && board[i][1]==currentPlayer &&  board[i][2]==currentPlayer) || 
             (board[0][i]==currentPlayer && board[1][i]==currentPlayer &&  board[2][i]==currentPlayer))
                    return true;

        if ((board[0][0]==currentPlayer && board[1][1]==currentPlayer && board[2][2]==currentPlayer) ||
            (board[0][2]==currentPlayer && board[1][1]==currentPlayer &&  board[2][0]==currentPlayer))
               return true;
        return false;
    }

    static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
              if (board[i][j]==' ')
                return false;
         return true;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char again;
        do {
            resetBoard();
            currentPlayer ='X';
            boolean finished =false;
            while (!finished) {
                displayBoard();
                System.out.println("Player " + currentPlayer + " enter row and column (1-3):");
                  int r=in.nextInt();
                  int c=in.nextInt();

                if (!placeSymbol(r-1,c-1)) {
                    System.out.println("Invalid move!");
                      continue;
                }
                if (hasWinner()) {
                    displayBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    finished = true;
                } 
                else if (isDraw()) {
                    displayBoard();
                    System.out.println("Draw!");
                    finished = true;
                } 
                else {
                    changeTurn();
                }

            }
            System.out.println("Play again? (y/n):");
            again = in.next().charAt(0); 

        } while (again=='y' || again=='Y');
    }
}

import java.util.*;

public class TicTacToe {
    static char[][] board = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
    static char current = 'X';

    static void printBoard() {
        System.out.println("-------------");
        for (char[] row : board) {
            System.out.print("| ");
            for (char c : row) System.out.print(c + " | ");
            System.out.println("\n-------------");
        }
    }

    static boolean isWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == current && board[i][1] == current && board[i][2] == current) return true;
            if (board[0][i] == current && board[1][i] == current && board[2][i] == current) return true;
        }
        if (board[0][0] == current && board[1][1] == current && board[2][2] == current) return true;
        if (board[0][2] == current && board[1][1] == current && board[2][0] == current) return true;
        return false;
    }

    static boolean isDraw() {
        for (char[] row : board)
            for (char c : row)
                if (c == ' ') return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            printBoard();
            System.out.println("Player " + current + ", enter row and column (1-3): ");
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            if (r < 0 || r > 2 || c < 0 || c > 2 || board[r][c] != ' ') {
                System.out.println("Invalid move, try again.");
                continue;
            }
            board[r][c] = current;
            if (isWin()) {
                printBoard();
                System.out.println("Player " + current + " wins!");
                break;
            }
            if (isDraw()) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
        sc.close();
    }
}

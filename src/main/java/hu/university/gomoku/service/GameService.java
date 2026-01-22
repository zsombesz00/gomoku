package hu.university.gomoku.service;

import hu.university.gomoku.model.Board;
import hu.university.gomoku.model.Player;

import java.util.Random;

// A játék fő logikáját kezeli
public class GameService {
    private final Board board;
    private final Player human;
    private final Player computer;
    private final Random random = new Random();

    public GameService(int rows, int cols, String humanName) {
        this.board = new Board(rows, cols);
        this.human = new Player(humanName, 'X');
        this.computer = new Player("Computer", 'O');
    }

    public void printBoard() {
        board.printBoard();
    }

    public boolean humanMove(int row, int col) {
        if (board.isEmpty(row, col)) {
            board.placeMark(row, col, human.getMark());
            return true;
        }
        return false;
    }

    public void computerMove() {
        int row, col;
        do {
            row = random.nextInt(board.getRows());
            col = random.nextInt(board.getCols());
        } while (!board.isEmpty(row, col));

        board.placeMark(row, col, computer.getMark());
        System.out.println("Computer lépett: sor=" + row + ", oszlop=" + col);
    }

    public char checkWinner() {
        char[][] grid = board.getGrid();

        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                char mark = grid[i][j];
                if (mark == ' ') continue;

                // vízszintes
                if (j + 3 < board.getCols() &&
                        mark == grid[i][j + 1] &&
                        mark == grid[i][j + 2] &&
                        mark == grid[i][j + 3]) return mark;

                // függőleges
                if (i + 3 < board.getRows() &&
                        mark == grid[i + 1][j] &&
                        mark == grid[i + 2][j] &&
                        mark == grid[i + 3][j]) return mark;

                // átló jobbra-le
                if (i + 3 < board.getRows() && j + 3 < board.getCols() &&
                        mark == grid[i + 1][j + 1] &&
                        mark == grid[i + 2][j + 2] &&
                        mark == grid[i + 3][j + 3]) return mark;

                // átló balra-le
                if (i + 3 < board.getRows() && j - 3 >= 0 &&
                        mark == grid[i + 1][j - 1] &&
                        mark == grid[i + 2][j - 2] &&
                        mark == grid[i + 3][j - 3]) return mark;
            }
        }
        return ' ';
    }
}

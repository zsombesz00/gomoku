package hu.university.gomoku;

import hu.university.gomoku.service.GameService;
import hu.university.gomoku.service.ScoreService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Játékos név bekérése
        System.out.print("Add meg a neved: ");
        String name = scanner.nextLine();

        // Játék inicializálása
        GameService game = new GameService(10, 10, name);
        ScoreService scoreService = new ScoreService();

        char winner = ' ';

        // Fő ciklus
        while (true) {
            game.printBoard();

            // Emberi lépés
            System.out.print("Add meg a lépésed (sor oszlop): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            boolean success = game.humanMove(row, col);
            if (!success) {
                System.out.println("Ez a mező már foglalt! Próbáld újra.");
                continue;
            }

            // Nyertes ellenőrzés ember után
            winner = game.checkWinner();
            if (winner != ' ') {
                game.printBoard();
                System.out.println("Nyertes: " + winner);
                break;
            }

            // Gépi lépés
            game.computerMove();

            // Nyertes ellenőrzés gép után
            winner = game.checkWinner();
            if (winner != ' ') {
                game.printBoard();
                System.out.println("Nyertes: " + winner);
                break;
            }
        }

        // Győzelem rögzítése
        if (winner == 'X') {
            scoreService.recordWin(name); // ember nyert
        } else if (winner == 'O') {
            scoreService.recordWin("Computer"); // gép nyert
        }

        // High score kiírás
        scoreService.printHighScores();

        System.out.println("Játék vége!");
    }
}

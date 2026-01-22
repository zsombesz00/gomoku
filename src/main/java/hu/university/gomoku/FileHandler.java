package hu.university.gomoku;

import hu.university.gomoku.model.Board;

import java.io.*;
import java.util.Scanner;

public class FileHandler {

    public static Board loadBoardFromFile(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            int rows = scanner.nextInt();
            int cols = scanner.nextInt();
            scanner.nextLine(); // új sor

            Board board = new Board(rows, cols);

            for (int r = 0; r < rows; r++) {
                String line = scanner.nextLine();
                for (int c = 0; c < cols && c < line.length(); c++) {
                    char value = line.charAt(c);
                    board.setCell(r, c, value);
                }
            }

            return board;
        } catch (FileNotFoundException e) {
            System.out.println("Fájl nem található, üres pályával indulunk.");
            return null;
        }
    }

    public static void saveBoardToFile(Board board, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            int rows = board.getRows();
            int cols = board.getCols();

            writer.println(rows + " " + cols);

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    writer.print(board.getCell(r, c)); // ✅ EZ A HELYES SOR
                }
                writer.println();
            }


            System.out.println("Játékállás mentve: " + filename);
        } catch (IOException e) {
            System.out.println("Hiba a fájl mentésekor: " + e.getMessage());
        }
    }
}

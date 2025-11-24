import java.util.Scanner;

import static java.lang.System.out;

public class TicTacToeGame {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int p1row;
        int p1col;
        int p2row;
        int p2col;
        boolean player1Valid;
        boolean player2Valid = false;
        boolean gameOver;
        boolean playAgain;
        clearBoard();
        displayBoard();
        do {
            clearBoard();
            do {
                do {
                    gameOver = false;
                    player1Valid = false;
                    p1col = InputHelper.getRangedInt(scan, "Enter X column", 1, 3) - 1;
                    p1row = InputHelper.getRangedInt(scan, "Enter X row", 1, 3) - 1;
                    if (isValidMove(p1row, p1col)) {
                        board[p1row][p1col] = "X";
                        player1Valid = true;
                        displayBoard();
                    } else {
                        out.println();
                        displayBoard();
                    }
                } while (!player1Valid);
                if (isColWin("X")) {
                    gameOver = true;
                }
                else if (isColWin("O")) {
                    gameOver = true;
                }
                if (isRowWin("X")) {
                    gameOver = true;
                }
                else if (isRowWin("O")) {
                    gameOver = true;
                }if (isDiagonalWin("X")) {
                    gameOver = true;
                }
                else if (isDiagonalWin("O")) {
                    gameOver = true;
                }
                do {
                    if (!gameOver) {
                        player2Valid = false;
                        p2col = InputHelper.getRangedInt(scan, "Enter O column", 1, 3) - 1;
                        p2row = InputHelper.getRangedInt(scan, "Enter O row", 1, 3) - 1;
                        if (isValidMove(p2row, p2col)) {
                            board[p2row][p2col] = "O";
                            player2Valid = true;
                            displayBoard();
                        } else {
                            out.println();
                            displayBoard();
                        }
                            if (isColWin("X")) {
                                gameOver = true;
                            } else if (isColWin("O")) {
                                gameOver = true;
                            }
                            if (isRowWin("X")) {
                                gameOver = true;
                            } else if (isRowWin("O")) {
                                gameOver = true;
                            }
                            if (isDiagonalWin("X")) {
                                gameOver = true;
                            } else if (isDiagonalWin("O")) {
                                gameOver = true;
                            }
                    }
                }while (!player2Valid);
            } while (!gameOver);
            playAgain = InputHelper.getYNConfirm(scan, "Play again?");
        } while (playAgain);
        out.println("Thanks for playing!");
    }

    private static final String[][] board = new String[3][3];

    private static void clearBoard() {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                board[r][c] = "-";
            }
        }
    }

    private static void displayBoard() {
        for (String[] strings : board) {
            for (int c = 0; c < board[0].length; c++) {
                out.print(strings[c] + " ");
            }
            //print new line
            out.println();
        }
    }

    private static boolean isValidMove(int row, int col) {
        boolean validMove = false;
        if (board[row][col].equals("-")) {
            validMove = true;
        } else {
            out.println("Enter a valid move");
        }
        return validMove;
    }

    private static boolean isColWin(String player) {
        boolean colOver = false;
        if (board[0][0].equals(player) & board[1][0].equals(player) & board[2][0].equals(player)) {
            out.println("Player " + player + " wins!!!");
            colOver = true;
        } else if (board[0][1].equals(player) & board[1][1].equals(player) & board[2][1].equals(player)) {
            out.println("Player " + player + " wins!!!");
            colOver = true;
        } else if (board[0][2].equals(player) & board[1][2].equals(player) & board[2][2].equals(player)) {
            out.println("Player " + player + " wins!!!");
            colOver = true;
        }
        return colOver;
    }

    private static boolean isRowWin(String player) {
        boolean rowOver = false;
        if (board[0][0].equals(player) & board[0][1].equals(player) & board[0][2].equals(player)) {
            out.println("Player " + player + " wins!!!");
            rowOver = true;
        } else if (board[1][0].equals(player) & board[1][1].equals(player) & board[1][2].equals(player)) {
            out.println("Player " + player + " wins!!!");
            rowOver = true;
        } else if (board[2][0].equals(player) & board[2][1].equals(player) & board[2][2].equals(player)) {
            out.println("Player " + player + " wins!!!");
            rowOver = true;
        }
        return rowOver;
    }

    private static boolean isDiagonalWin(String player) {
        boolean diagOver = false;
        if (board[0][0].equals(player) & board[1][1].equals(player) & board[2][2].equals(player)) {
            out.println("Player " + player + " wins!!!");
            diagOver = true;
        } else if (board[0][2].equals(player) & board[1][1].equals(player) & board[2][0].equals(player)) {
            out.println("Player " + player + " wins!!!");
            diagOver = true;
        }
        return diagOver;
    }
}

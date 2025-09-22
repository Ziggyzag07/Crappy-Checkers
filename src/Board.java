public class Board {
    public static String[][] ChessBoard = new String[8][8];

    public static void initBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                ChessBoard[i][j] = "[]";

            }
        }
    }
    public static void printBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(ChessBoard[i][j]);
            }
            System.out.println("\t");
        }
    }
}


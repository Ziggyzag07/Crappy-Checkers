public class Board {
    private static String[][] CheckersBoard = new String[8][8];
    private final static String Piece = "[O]";
    private final static String Emp = "[ ]";


    public static void initBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                CheckersBoard[i][j] = Emp;
            }
        }
    }
    public static void printBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(CheckersBoard[i][j]);
            }
            System.out.println("\t");
        }
    }
    public static void UpdateBoard(String state,int x, int y) {
        switch (state) {
            case "Piece": CheckersBoard[x][y] = Piece;
            break;
            case "Emp": CheckersBoard[y][x] = Emp;
            break;
        }
    }
}


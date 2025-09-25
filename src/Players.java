public class Players {
    private int PlayerID;
    private String playerName;
    private Pieces[] pieces = new Pieces[12];

    public Players(int PlayerID) {
        this.PlayerID = PlayerID;
        IntPieces();
        this.pieces = pieces;

    }
private int getPlayerID() {
        return PlayerID;
}

private void IntPieces() {
    int x = 0;
    int y = 0;
    boolean flip = false;
        if(PlayerID == 0) {
            y = 1;
            for (int i = 0; i < pieces.length; i++) {
                pieces[i] = new Pieces(this, new Point(x, y));
                Board.UpdateBoard("Piece", x, y);
                y = y + 2;
                if (y >= 8) {
                    if (flip) {
                        y = 1;
                    }else {
                        y = 0;
                    }
                    flip = !flip;
                    x = x + 1;
                }


                }
        } else {
            x = 7;
            for (int i = 0; i < pieces.length; i++) {
                pieces[i] = new Pieces(this, new Point(x, y));
                Board.UpdateBoard("Piece", x, y);
                y = y + 2;
                if (y >= 8) {
                    if (x % 2 == 0){
                        y = 0;
                    } else {
                        y = 1;
                    }
                    x = x - 1;
                }
            }
        }
    }


}


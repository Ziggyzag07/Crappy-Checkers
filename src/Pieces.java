public class Pieces {
    private final Players players;
    private boolean isAlive;
    private Point CurrentPoint;
    private Point LastPoint;
public Pieces( Players players, Point CurrentPoint) {
    this.players = players;
    this.isAlive = true;
    this.CurrentPoint = CurrentPoint;
    this.LastPoint = null;
    }
}

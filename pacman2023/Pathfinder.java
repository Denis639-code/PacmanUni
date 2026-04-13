import java.util.List;

/**
* A pathfinder is used to navigate the maze from start to goal.
*/
public interface Pathfinder {
    public List<int[]> findPath(double startX, double startY, double goalX, double goalY);
}

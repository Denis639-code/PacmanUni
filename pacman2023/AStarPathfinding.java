import java.util.*;

/**
* This class does pathfinding in the maze,
* using the A* method.
*/
public class AStarPathfinding implements Pathfinder {
    private MazeProxy maze;
    private int tileSize;

    /**
    * Constructor for AStarPathfinding.
    */
    public AStarPathfinding(MazeProxy maze) {
        this.maze = maze;
        this.tileSize = maze.getTileSize();
    }

    /**
    * Returns a list of points, that the ghost can use to navigate the maze from start to goal.
    * Uses screen coordinates.
    */
    public List<int[]> findPath(double startX, double startY, double goalX, double goalY) {
        int startXTile = this.maze.getClosestFloorTileX(startX, startY);
        int startYTile = this.maze.getClosestFloorTileY(startX, startY);
        int goalXTile = this.maze.getClosestFloorTileX(goalX, goalY);
        int goalYTile = this.maze.getClosestFloorTileY(goalX, goalY);

        return _findPath(startXTile, startYTile, goalXTile, goalYTile); 
    }

    /**
    * Returns a list of points, that the ghost can use to navigate the maze from start to goal.
    * Uses array coordinates.
    */
    private List<int[]> _findPath(int startX, int startY, int goalX, int goalY) {
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingDouble(Node::getFCost));
        Set<Node> closedSet = new HashSet<>();
        Map<Node, Node> cameFrom = new HashMap<>();
        Map<Node, Double> gScore = new HashMap<>();
        Node startNode = new Node(startX, startY, 0, heuristic(startX, startY, goalX, goalY));
        openList.add(startNode);
        gScore.put(startNode, 0.0);

        while (!openList.isEmpty()) {
            Node currentNode = openList.poll();
            if (currentNode.x == goalX && currentNode.y == goalY) {
                return reconstructPath(cameFrom, currentNode);
            }
            closedSet.add(currentNode);
            for (int[] neighbor : getNeighbors(currentNode.x, currentNode.y)) {
                int neighborX = neighbor[0];
                int neighborY = neighbor[1];
                if (maze.isWall(neighborX * tileSize, neighborY * tileSize)) {
                    continue;
                }
                Node neighborNode = new Node(neighborX, neighborY, 0, heuristic(neighborX, neighborY, goalX, goalY));
                if (!closedSet.contains(neighborNode)) {
                    double tentativeGScore = gScore.get(currentNode) + 1;
                    if (tentativeGScore < gScore.getOrDefault(neighborNode, Double.POSITIVE_INFINITY)) {
                        cameFrom.put(neighborNode, currentNode);
                        gScore.put(neighborNode, tentativeGScore);
                        neighborNode.gCost = tentativeGScore;
                        openList.add(neighborNode);
                    }
                }
            }
        }
        return new ArrayList<>();
    }

    /**
    * Constructs a path (on the form of a list of points) from a map computed by _findPath.
    */
    private List<int[]> reconstructPath(Map<Node, Node> cameFrom, Node currentNode) {
        List<int[]> path = new ArrayList<>();
        while (cameFrom.containsKey(currentNode)) {
            path.add(new int[]{currentNode.x, currentNode.y});
            currentNode = cameFrom.get(currentNode);
        }
        Collections.reverse(path);
        return path;
    }

    /**
    * Heuristic for finding the best candidate node to explore.
    * Manhattan distance.
    */
    private double heuristic(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }


    /**
    * returns a list of neighbors that are not walls.
    */
    private List<int[]> getNeighbors(int x, int y) {
        List<int[]> neighbors = new ArrayList<>();
        if (!maze.isWall((x + 1) * tileSize, y * tileSize)) neighbors.add(new int[]{x + 1, y});
        if (!maze.isWall((x - 1) * tileSize, y * tileSize)) neighbors.add(new int[]{x - 1, y});
        if (!maze.isWall(x * tileSize, (y + 1) * tileSize)) neighbors.add(new int[]{x, y + 1});
        if (!maze.isWall(x * tileSize, (y - 1) * tileSize)) neighbors.add(new int[]{x, y - 1});
        return neighbors;
    }

    /**
    * Node used for pathfinding.
    */
    private class Node {
        public int x, y;
        public double gCost, hCost;

        /**
        * Constructor for Node.
        */
        public Node(int x, int y, double gCost, double hCost) {
            this.x = x;
            this.y = y;
            this.gCost = gCost;
            this.hCost = hCost;
        }

        /**
        * returns the cost of getting to the node.
        */
        public double getFCost() {
            return this.gCost + this.hCost;
        }

        /**
        * Returns a hashcode for the node.
        // */
        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        /**
        * Checks if the node equals object obj.
        */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Node node = (Node) obj;
            return x == node.x && y == node.y;
        }
    }
}

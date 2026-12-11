import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class MazeReader {
    public Maze readMaze(String name, Scanner in) {
        int startRow = in.nextInt();
        int startCol = in.nextInt();
        int startDir = Maze.directionIndex(in.next().charAt(0));
        int goalRow = in.nextInt();
        int goalCol = in.nextInt();

        Maze m = new Maze(name, startRow, startCol, startDir, goalRow, goalCol);

        while (true) {
            int r = in.nextInt();
            if (r == 0) return m;               // a lone 0 ends the maze
            int c = in.nextInt();
            String group = in.next();
            while (!group.equals("*")) {
                m.addSign(r, c, group);
                group = in.next();
            }
        }
    }

    public void printPath(Intersection end) {
        Deque<Intersection> path = new ArrayDeque<>();
        for (Intersection s = end; s != null; s = s.parent) path.push(s);   // reverses

        int i = 0;
        StringBuilder line = new StringBuilder(" ");
        for (Intersection s : path) {
            line.append(" (").append(s.row).append(',').append(s.col).append(')');
            if (++i % 10 == 0 || i == path.size()) {
                System.out.println(line);
                line = new StringBuilder(" ");
            }
        }
    }
}

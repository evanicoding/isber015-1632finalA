import java.util.ArrayDeque;
import java.util.Queue;

public class Maze {
    private static final String DIRS = "NESW";     // clockwise: 0=N 1=E 2=S 3=W
    private static final int[] DR = {-1, 0, 1, 0};
    private static final int[] DC = {0, 1, 0, -1};
    private static final int SIZE = 10;            // indexes 1..9 are used
    private String mazeName;
    private int startRow, startCol, startDir, goalRow, goalCol;
    private int[][][] maze = new int[10][10][4];

    public Maze(String mazeName, int startRow, int startCol, int startDir, int goalRow, int goalCol) {
        this.mazeName = mazeName;
        this.startRow = startRow;
        this.startCol = startCol;
        this.startDir = startDir;
        this.goalRow = goalRow;
        this.goalCol = goalCol;
    }

    public static int directionIndex(char direction) {
        return DIRS.indexOf(direction);
    }

    public void addSign(int r, int c, String group) {
        int h = directionIndex(group.charAt(0));
        for (int i = 1; i < group.length(); i++) {
            char ch = group.charAt(i);
            int turn = ch == 'L' ? 3 : ch == 'R' ? 1 : 0;
            maze[r][c][h] |= 1 << ((h + turn) % 4);
        }
    }

    public String getMazeName() {
        return mazeName;
    }

    public Intersection solve() {
        boolean[][][] visited = new boolean[SIZE][SIZE][4];
        Queue<Intersection> queue = new ArrayDeque<>();

        // The first move is forced by the starting direction
        int r = startRow + DR[startDir];
        int c = startCol + DC[startDir];
        if (!inside(r, c)) return null;
        visited[r][c][startDir] = true;
        queue.add(new Intersection(r, c, startDir,
                new Intersection(startRow, startCol, startDir, null)));

        while (!queue.isEmpty()) {
            Intersection s = queue.remove();
            if (s.row == goalRow && s.col == goalCol) return s;

            for (int d = 0; d < 4; d++) {
                if ((maze[s.row][s.col][s.heading] & (1 << d)) == 0) continue;
                int nr = s.row + DR[d];
                int nc = s.col + DC[d];
                if (inside(nr, nc) && !visited[nr][nc][d]) {
                    visited[nr][nc][d] = true;
                    queue.add(new Intersection(nr, nc, d, s));
                }
            }
        }
        return null;
    }

    private static boolean inside(int r, int c) {
        return r >= 1 && r < SIZE && c >= 1 && c < SIZE;
    }

}

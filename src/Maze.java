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

    public Intersection solve(){
        return null;
    }

}

public class Maze {
    String mazeName;
    int startRow, startCol, startDir, goalRow, goalCol;
    int[][][] maze = new int[10][10][4];

    public Maze(String mazeName, int startRow, int startCol, int startDir, int goalRow, int goalCol) {
        this.mazeName = mazeName;
        this.startRow = startRow;
        this.startCol = startCol;
        this.startDir = startDir;
        this.goalRow = goalRow;
        this.goalCol = goalCol;
    }


}

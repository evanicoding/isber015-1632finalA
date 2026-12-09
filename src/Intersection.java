public class Intersection {
    final int row, col, heading;
    final Intersection parent;                     // previous state on the route

    Intersection(int row, int col, int heading, Intersection parent) {
            this.row = row;
            this.col = col;
            this.heading = heading;
            this.parent = parent;
    }
}


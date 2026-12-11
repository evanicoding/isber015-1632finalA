import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner console = new Scanner(System.in);
        System.out.print("Enter the name of the input file: ");
        String fileName = console.nextLine().trim();

        try (Scanner in = new Scanner(new File(fileName))) {
            MazeReader reader = new MazeReader();
            while (in.hasNext()) {
                String name = in.next();
                if (name.equals("END")) break;

                Maze maze = reader.readMaze(name, in);
                System.out.println(maze.getMazeName());
                Intersection end = maze.solve();
                if (end == null) System.out.println("  No Solution Possible");
                else {reader.printPath(end);}
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open file: " + fileName);
        } catch (NoSuchElementException e) {
            System.out.println("The input file is not in the expected format.");
        }
    }
}
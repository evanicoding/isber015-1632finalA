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
            while (in.hasNext()) {
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open file: " + fileName);
        } catch (NoSuchElementException e) {
            System.out.println("The input file is not in the expected format.");
        }
    }
}
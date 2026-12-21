package week4;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Question22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String filename = sc.nextLine();

        try (FileReader file = new FileReader(filename)) {

            int data;

            while ((data = file.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");

        } catch (IOException e) {
            System.out.println("Error reading file!");
        }
    }
}
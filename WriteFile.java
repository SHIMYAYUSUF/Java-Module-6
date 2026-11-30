import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

    public static void main(String[] args) {

        try {

            FileWriter fw = new FileWriter("college.txt");

            fw.write("Welcome to Java Programming");
            fw.close();

            System.out.println("File created successfully");

        } catch (IOException e) {

            System.out.println("Error occurred");
        }
    }
}
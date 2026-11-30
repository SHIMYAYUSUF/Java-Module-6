import java.io.FileWriter;
import java.io.IOException;

public class AppendFile {

    public static void main(String[] args) {

        try {

            FileWriter fw = new FileWriter("college.txt", true);

            fw.write("\nDepartment: Computer Science");

            fw.close();

            System.out.println("Data added successfully");

        } catch (IOException e) {

            System.out.println("Error occurred");
        }
    }
}
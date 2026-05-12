import java.io.*;

public class FileHandlingSystem_11 {

    public static void main(String[] args) {

        FileReader file = null;

        try {

            file = new FileReader("student.txt");

            BufferedReader br =
                    new BufferedReader(file);

            String line;

            while((line = br.readLine()) != null) {

                System.out.println(line);
            }

        }
        catch(FileNotFoundException e) {

            System.out.println("File Not Found");
        }
        catch(IOException | NullPointerException e) {

            System.out.println("Error : " + e);
        }
        finally {

            System.out.println("File Operation Completed");
        }
    }
}
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class MyReadFileIO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter the name of the file you want to read.");
            System.out.println("Or Enter exit to close program.");
            String userSearch = scanner.nextLine();
            if (userSearch.equals("exit")) {
                System.out.println("Exiting... ");
                break;
            }
            try {

                Scanner fileScan = new Scanner(new FileReader(userSearch));
                while(fileScan.hasNext()){
                    String content = fileScan.nextLine();
                    System.out.println(content);
                }
                fileScan.close();

            } catch (FileNotFoundException e) {
                System.err.println("Error reading file, " + e.getMessage());
            }
        }
        scanner.close();
    }

}
import java.io.File;
import java.io.FileNotFoundException; 
import java.util.Scanner;

public class search {
    
    public static void main(String[] args) {

        if (args.length < 2 || args.length > 3) {
            System.out.println("Command structure: java search <pattern> <file>");
            System.out.println("Alternative: java search <pattern> <file> -i");
            return; 
        }

        String pattern = args[0];
        String filename = args[1];
        boolean ignoreCase = false;  

        if (args.length == 3) {
            String option = args[2]; 

            if (!option.equals("-i")) {
                System.out.println("You can only use option: '-i'");
                return; 
            }

            ignoreCase = true; 
        }

        File file = new File(filename);

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                
                String line = reader.nextLine();

                if (ignoreCase) {
                    if (line.toLowerCase().contains(pattern.toLowerCase())) {
                        System.out.println(line);
                    }
                } else {
                    if (line.contains(pattern)) {
                        System.out.println(line);
                    }
                } 
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + filename);
        }
    }
}
import java.io.File;
import java.io.FileNotFoundException; 
import java.util.Scanner;

public class Search {
    
    public static void main(String[] args) {

        if (args.length < 2 || args.length > 3) {
            System.out.println("Command structure: java search <pattern> <file>");
            System.out.println("Alternative: java search <pattern> <file> -i");
            System.out.println("Use -i to ignore case when searching.");
            return; 
        }

        String pattern = args[0];
        String fileName = args[1];
        boolean ignoreCase = false;  

        if (pattern.isEmpty()) {
            System.out.println("Pattern cannot be empty");
            return;
        }

        if (args.length == 3) {
            String option = args[2]; 

            if (!option.equals("-i")) {
                System.out.println("You can only use option: '-i'");
                return; 
            }

            ignoreCase = true; 
        }

        File file = new File(fileName);
        String searchPattern = ignoreCase ? pattern.toLowerCase() : pattern;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                
                String line = reader.nextLine();

                if (ignoreCase) {
                    if (line.toLowerCase().contains(searchPattern)) {
                        System.out.println(line);
                    }
                } else {
                    if (line.contains(searchPattern)) {
                        System.out.println(line);
                    }
                } 
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + fileName);
        }
    }
}
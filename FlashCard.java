import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String,String> map = new HashMap<>();
        
        Scanner scan = new Scanner(System.in);

        System.out.println("Choose which file you want to practice:\n 1. glossary\n 2. numbers\n 3. periodic");

        int file;
        while (true) {
            System.out.println("\nEnter the corresponding number: ");
            String n = scan.nextLine();

            try {
                file = Integer.parseInt(n);

                if (file == 1 || file == 2 || file == 3) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter integer 1-3.");
            }
        }

        // Set up file reading
        String fileName = "";   
        switch (file) {
            case 1:
                fileName = "data/glossary.txt";
                break;
            case 2:
                fileName = "data/numbers.txt";
                break;
            case 3:
                fileName = "data/periodic.txt";
                break;
        }

        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        info.nextLine();
        
        
        String key;
        String value;

        
        while (info.hasNext())   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info.next();  
            try {
                value = info.next();
            } catch (NoSuchElementException e) {
                break;
            }
            
            //Add the <key, value> pair to the map
            map.put(key,value.trim());
        }

        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName,true));
        // Interact with user, getting keys and displaying value
        
        boolean cont = true;
        while (cont) {
            System.out.println("Practicing " + keyInfo + 
                                "\n\nMain Menu" + 
                                "\n 1. Practice Terms" + 
                                "\n 2. Take a Quiz" + 
                                "\n 3. Quit");

            int choice;
            while (true) {
                System.out.println("\nEnter the corresponding number: ");
                String n = scan.nextLine();

                try {
                    choice = Integer.parseInt(n);

                    if (choice == 1 || choice == 2 || choice == 3) {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter an integer 1-3.");
                }
            }

            switch (choice) {
                case 1:
                    while (true) {
                        System.out.println("\nEnter a key for a value: ");
                        String input = scan.nextLine();

                        String infoString = map.get(input);

                        if (infoString == null) {
                            System.out.println("No information available");
                            
                            System.out.println("\nDo you want to enter a new value for this key? (y/n)");
                            String answer = scan.nextLine().trim().toLowerCase();

                            if (answer.equals("y") || answer.equals("yes")) {
                                System.out.println("\nEnter new value for this key: ");
                                String newValue = scan.nextLine();

                                map.put(input,newValue);
                                writer.write(input + "#" + newValue);
                                writer.newLine();
                                writer.flush();
                            }
                        }
                        else {
                            System.out.println("Value: " + infoString);
                        }

                        System.out.println("\nDo you want to quit? (y/n)");
                        String answer = scan.nextLine().trim().toLowerCase();

                        if (answer.equals("y") || answer.equals("yes")) {
                            break;
                        }
                        else {
                            continue;
                        }
                    }
                    break;

                case 2:
                    int correct = 0;
                    int wrong = 0;

                    ArrayList<String> keys = new ArrayList<>(map.keySet());

                    if (map.size() == 0) {
                        System.out.println("\nNo terms available.");
                        break;
                    }

                    for (int i = 0; i < Math.min(10,map.size()); i++) {
                        int index = (int)(Math.random() * keys.size());
                        String term = keys.get(index);

                        System.out.println("\nWrite the definition of: " + term); 
                        String response = scan.nextLine().trim().toLowerCase();

                        if (response.equalsIgnoreCase(map.get(term))) {
                            System.out.println("Congrats, you got it right!");
                            correct++;
                        }
                        else {
                            System.out.println("Sorry, you got it wrong.");
                            wrong++;
                        }
                        keys.remove(index);
                    }
                    System.out.println("\nYou got " + correct + " correct, and " + wrong + " wrong.\n");
                    break;

                case 3:
                    cont = false;
                    break;
            }
        }

        scan.close();
        writer.close();
        info.close();
    }
} 

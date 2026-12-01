import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String,String> map = new HashMap<>();
        
        // Set up file reading   
        String fileName = "data/numbers.txt";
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
            info.nextLine();
            
            //Add the <key, value> pair to the map
            map.put(key,value);
        }

        BufferedWriter writer = new BufferedWriter(new FileWriter("data/numbers.txt",true));
        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        
        while (true) {
            System.out.println("\nEnter a key for a value: ");
            String input = scan.nextLine();

            String infoString = map.get(input);

            if (infoString == null) {
                System.out.println("No information available");
                
                System.out.println("\nEnter new value for this key: ");
                String newValue = scan.nextLine();

                map.put(input,newValue);
                writer.write(input + "#" + newValue);
                writer.newLine();
                writer.flush();
            }
            else {
                System.out.println("Value: " + infoString);
            }
        }
    }
} 

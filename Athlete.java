import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Class represents an athlete in the olympics extending Person with an event name and file
 * input and output helpers.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/17/2026
 */
public class Athlete extends Person 
{

    private String eventName;
    private String inputFile;
    private String outputFile;

    public static final int ARRAY_SIZE = 4;

    /**
     * Default constructor that sets both name and eventName to "TBD".
     */
    public Athlete() 
    {
        super("TBD");
        eventName = "TBD";
    }

    /**
     * constructor with parameters that sets both name and eventName.
     *
     * @param inName      The athlete's name.
     * @param inEventName The event the athlete competes in.
     */
    public Athlete(String inName, String inEventName) 
    {
        super(inName);
        eventName = inEventName;
    }

    /**
     * Prompts the user for a valid input and output file paths and stores them.
     */
    public void setFileNames() 
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to athletes.csv: ");
        String path = keyboard.nextLine().trim();
        File file = new File(path);

        while (!file.exists()) {
            System.out.print("File not found. Enter the path to athletes.csv: ");
            path = keyboard.nextLine().trim();
            file = new File(path);
        }
        inputFile = path;

        System.out.print("Enter the path for the output file such as final.txt: ");
        outputFile = keyboard.nextLine().trim();
    }

    /**
     * Reads athlete records from the input file intoo Athlete array.
     *
     * @return Array of Athlete objects populated from the file.
     * @throws IOException If an error occurs while opening or reading the file.
     */
    public Athlete[] csv2Array() throws IOException 
    {
        Athlete[] athletes = new Athlete[ARRAY_SIZE];
        File file = new File(inputFile);
        Scanner input = new Scanner(file);
        int index = 0;

        while (input.hasNextLine() && index < ARRAY_SIZE) 
        {
            String line = input.nextLine().trim();
            if (line.isEmpty()) 
            {
                continue;
            }

            String[] parts;
            if (line.contains(",")) 
            {
                parts = line.split("\\s*,\\s*", 2);
            } else if (line.contains("\t")) 
            {
                parts = line.split("\\t+", 2);
            } else 
            {
                parts = line.split("\\s{2,}", 2);
            }

            String name = parts[0].trim();
            String event = parts.length > 1 ? parts[1].trim() : "TBD";
            athletes[index] = new Athlete(name, event);
            index++;
        }

        input.close();
        return athletes;
    }

    /**
     * Sets the athlete event name.
     *
     * @param newEventName The new event name to assign.
     */
    public void setEventName(String newEventName) 
    {
        eventName = newEventName;
    }

    /**
     * Apends a message header, column headers and athlete rows to the output file.
     *
     * @param inArray The array of Athlete objects to write.
     * @param inMsg   The section header message.
     * @throws IOException If an error occurs while writing to the output file.
     */
    public void printArray2File(Athlete[] inArray, String inMsg) throws IOException 
    {
        FileWriter fw = new FileWriter(outputFile, true);
        PrintWriter out = new PrintWriter(fw);

        out.println(inMsg);
        out.println("Athlete\t\tEvent Name");

        for (Athlete athlete : inArray) 
        {
            if (athlete != null) 
            {
                out.println(athlete.toString());
            }
        }

        out.println();
        out.close();
    }

    /**
     * Returns athlete name,a tab, and the event name.
     *
     * @return Formatted string representing athlete.
     */
    @Override
    public String toString() 
      {
        return getName() + "\t" + eventName;
    }
}

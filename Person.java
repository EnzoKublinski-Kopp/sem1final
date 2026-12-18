/**
 * Represents a person with a name for the Olympics registration system.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/17/2026
 */
public class Person 
{

    private String name;

    /**
     * Default constructor that initializes name to "TBD".
     */
    public Person() 
    {
        name = "TBD";
    }

    /**
     * Constructor with params that sets the person's name.
     *
     * @param inName The name to assign.
     */
    public Person(String inName) {
        name = inName;
    }

    /**
     * Sets the person's name.
     *
     * @param inName The new name to assign.
     */
    public void setName(String inName) 
    {
        name = inName;
    }

    /**
     * Gets the person's name.
     *
     * @return The current name value.
     */
    public String getName() 
    {
        return name;
    }

    /**
     * Returns the person's name as a string.
     *
     * @return The name field.
     */
    @Override
    public String toString() 
    {
        return name;
    }
}
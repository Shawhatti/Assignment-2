package application;
/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Stores information about a medical procedure
 * performed on a patient.
 * Due: 06/29/2026
 * Platform/compiler: Java
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Adam Shawhatti
 */

public class Procedure
{
    private String procedureName;
    private String procedureDate;
    private String practitionerName;
    private double charges;

    /**
     * No-argument constructor.
     * Initializes fields to default values.
     */
    public Procedure()
    {
        procedureName = "";
        procedureDate = "";
        practitionerName = "";
        charges = 0.0;
    }

    /**
     * Constructor that initializes name and date.
     *
     * @param name Procedure name
     * @param date Procedure date
     */
    public Procedure(String name, String date)
    {
        procedureName = name;
        procedureDate = date;
        practitionerName = "";
        charges = 0.0;
    }

    /**
     * Constructor that initializes all procedure data.
     */
    public Procedure(String name, String date,
                     String practitioner, double cost)
    {
        procedureName = name;
        procedureDate = date;
        practitionerName = practitioner;
        charges = cost;
    }
    

    // Accessors

    public String getProcedureName()
    {
        return procedureName;
    }

    public String getProcedureDate()
    {
        return procedureDate;
    }

    public String getPractitionerName()
    {
        return practitionerName;
    }

    public double getCharges()
    {
        return charges;
    }
    public double getCharge()
    {
        return charges;
    }

    // Mutators

    public void setProcedureName(String name)
    {
        procedureName = name;
    }

    public void setProcedureDate(String date)
    {
        procedureDate = date;
    }

    public void setPractitionerName(String practitioner)
    {
        practitionerName = practitioner;
    }

    public void setCharges(double cost)
    {
        charges = cost;
    }

    /**
     * Returns all procedure information as a string.
     *
     * @return Procedure information
     */
    public String toString()
    {
        String output = "";

        output += "Procedure: " + procedureName + "\n";
        output += "Procedure Date: " + procedureDate + "\n";
        output += "Practitioner: " + practitionerName + "\n";
        output += "Charge: $" + charges;

        return output;
    }
}
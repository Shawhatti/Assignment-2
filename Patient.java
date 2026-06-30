package application;
/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Stores patient information including name,
 * address, phone number, and emergency contact information.
 * Due: 06/29/2026
 * Platform/compiler: Java
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Adam Shawhatti
 */

public class Patient
{
    private String firstName;
    private String middleName;
    private String lastName;
    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;
    private String phoneNumber;
    private String emergencyName;
    private String emergencyPhone;

    /**
     * No-argument constructor.
     * Initializes all fields to empty strings.
     */
    public Patient()
    {
        firstName = "";
        middleName = "";
        lastName = "";
        streetAddress = "";
        city = "";
        state = "";
        zipCode = "";
        phoneNumber = "";
        emergencyName = "";
        emergencyPhone = "";
    }

    /**
     * Constructor that initializes the patient's name.
     *
     * @param first Patient's first name
     * @param middle Patient's middle name
     * @param last Patient's last name
     */
    public Patient(String first, String middle, String last)
    {
        firstName = first;
        middleName = middle;
        lastName = last;

        streetAddress = "";
        city = "";
        state = "";
        zipCode = "";
        phoneNumber = "";
        emergencyName = "";
        emergencyPhone = "";
    }

    /**
     * Constructor that initializes all patient information.
     */
    public Patient(String first, String middle, String last,
                   String address, String cityName, String stateName,
                   String zip, String phone,
                   String emergencyContactName,
                   String emergencyContactPhone)
    {
        firstName = first;
        middleName = middle;
        lastName = last;
        streetAddress = address;
        city = cityName;
        state = stateName;
        zipCode = zip;
        phoneNumber = phone;
        emergencyName = emergencyContactName;
        emergencyPhone = emergencyContactPhone;
    }

   

    public String getFirstName()
    {
        return firstName;
    }

    public String getMiddleName()
    {
        return middleName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public String getStreetAddress()
    {
        return streetAddress;
    }

    public String getCity()
    {
        return city;
    }

    public String getState()
    {
        return state;
    }

    public String getZipCode()
    {
        return zipCode;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public String getEmergencyName()
    {
        return emergencyName;
    }

    public String getEmergencyPhone()
    {
        return emergencyPhone;
    }

    // Mutators

    public void setFirstName(String first)
    {
        firstName = first;
    }

    public void setMiddleName(String middle)
    {
        middleName = middle;
    }

    public void setLastName(String last)
    {
        lastName = last;
    }

    public void setStreetAddress(String address)
    {
        streetAddress = address;
    }

    public void setCity(String cityName)
    {
        city = cityName;
    }

    public void setState(String stateName)
    {
        state = stateName;
    }

    public void setZipCode(String zip)
    {
        zipCode = zip;
    }

    public void setPhoneNumber(String phone)
    {
        phoneNumber = phone;
    }

    public void setEmergencyName(String name)
    {
        emergencyName = name;
    }

    public void setEmergencyPhone(String phone)
    {
        emergencyPhone = phone;
    }

    /**
     * Builds and returns the patient's full name.
     *
     * @return Full name
     */
    public String buildFullName()
    {
        return firstName + " " + middleName + " " + lastName;
    }

    /**
     * Builds and returns the patient's complete address.
     *
     * @return Full address
     */
    public String buildAddress()
    {
        return streetAddress + " " + city + " " + state + " " + zipCode;
    }

    /**
     * Builds and returns emergency contact information.
     *
     * @return Emergency contact information
     */
    public String buildEmergencyContact()
    {
        return emergencyName + " " + emergencyPhone;
    }

    /**
     * Returns all patient information as a string.
     *
     * @return Patient information
     */
    public String toString()
    {
        String output = "";

        output += "Name: " + buildFullName() + "\n";
        output += "Address: " + buildAddress() + "\n";
        output += "Phone Number: " + phoneNumber + "\n";
        output += "Emergency Contact: "
                + buildEmergencyContact();

        return output;
    }
}
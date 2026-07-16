/**
 * Represents one person receiving Deferred Action for Childhood Arrivals (DACA).
 * 
 * <TODO: add @author info here for all group-mates!>
 *
 *	@version 1.0
 **/

//TODO: Complete UML class diagram
/* UML CLASS DIAGRAM:
-----------------------------------------
<class name>
-----------------------------------------
<data, i.e. variables>
-----------------------------------------
<actions, i.e. methods>
-----------------------------------------
*/

public class DACArecipient
{
	/***** INSTANCE VARIABLES *****/
	//TODO: Declare the instance variables. 
    private String surname;
    private String givenName;
    private String ucsisNumber;
    private String countryOfOrigin;
    private int birthday;
    private int validFromDate;
    private int expirationDate;
    private char sex;
    /***** ACCESSORS *****/
	//TODO: Write the getter for each instance variable. Remember to include documentation for each method.
    public String getSurname() {
        return this.surname;
    }

    public String getGivenName() {
        return this.givenName;
    }

    public String getUcsisNumber() {
        return this.ucsisNumber;
    }

    public String getCountryOfOrigin() {
        return this.countryOfOrigin;
    }

    public int getBirthday() {
        return this.birthday;
    }

    public int getValidFromDate() {
        return this.validFromDate;
    }

    public int getExpirationDate() {
        return this.expirationDate;
    }

    public char getSex() {
        return this.sex;
    }
	/***** MUTATORS *****/
	//TODO: Write the setter for each instance variable. Remember to include documentation for each method.
    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setGivenname(String givenName) {
        this.givenName = givenName;
    }

    public void setUcsisNUmber(String ucsisNumber) {
        this.ucsisNumber = ucsisNumber;
    }

    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }

    public void setBirthday(int birthday) {
        this.birthday = birthday;
    }

    public void setValidFromDate(int validFromDate) {
        this.validFromDate = validFromDate;
    }

    public void setExpirationDate(int expirationDate) {
        this.expirationDate = expirationDate;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }
	//TODO: Write the setAll method. Remember to include documentation.
    public void setAll(String surname, String givenName, String ucsisNumber, String countryOfOrigin, int birthday, int validFromDate, int expirationDate, char sex) {
        setSurname(surname);
        setGivenname(givenName);
        setUcsisNUmber(ucsisNumber);
        setCountryOfOrigin(countryOfOrigin);
        setBirthday(birthday);
        setValidFromDate(validFromDate);
        setExpirationDate(expirationDate);
        setSex(sex);
    }
}
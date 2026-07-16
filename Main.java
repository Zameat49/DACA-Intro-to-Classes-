/********************************************
*	DEVELOPER:	<name>
* COLLABORATORS: <names>
*	LAST MODIFIED:	<date>
********************************************/
/********************************************
*	DACArecipient Tester
*********************************************
*	PROGRAM DESCRIPTION:
*	This program is to test methods of the DACArecipient class.
*********************************************/

class Main 
{
  public static void main(String[] args) 
	{
    //TODO PART 3: test your setter/getter here!
        DACArecipient recipient1 = new DACArecipient();
        recipient1.setAll("Mendez", "Javier", "56-3-445", "Venezuela", 2451564, 3956753, 3956840, 'M');
        System.out.println("Person 1");
        System.out.println("-----------------------------");
        System.out.println("Surname: " + recipient1.getSurname());
        System.out.println("Given Name: " + recipient1.getGivenName());
        System.out.println("USCIS Number: " + recipient1.getUcsisNumber());
        System.out.println("Country of Origin: " + recipient1.getCountryOfOrigin());
        System.out.println("Birthday(JDN): " + recipient1.getBirthday());
        System.out.println("Valid From Day (JDN): " + recipient1.getValidFromDate());
        System.out.println("Expiration Date(JDN): " + recipient1.getExpirationDate());
        System.out.println("Sex: " + recipient1.getSex());


          DACArecipient recipient2 = new DACArecipient();
          recipient2.setAll("Zamir", "Jacob", "78-9-438", "United States of America", 2454886, 2461238, 2462699, 'M');
          System.out.println("\nPerson 2");
          System.out.println("-----------------------------");
          System.out.println("Surname: " + recipient2.getSurname());
          System.out.println("Given Name: " + recipient2.getGivenName());
          System.out.println("USCIS Number: " + recipient2.getUcsisNumber());
          System.out.println("Country of Origin: " + recipient2.getCountryOfOrigin());
          System.out.println("Birthday(JDN): " + recipient2.getBirthday());
          System.out.println("Valid From Day (JDN): " + recipient2.getValidFromDate());
          System.out.println("Expiration Date(JDN): " + recipient2.getExpirationDate());
          System.out.println("Sex: " + recipient2.getSex());
  }
}
public class Menu
{
    private ContactManager manager = new ContactManager();

    public void showMenu()
    {
        String input;

        do {
            System.out.println("1- enter ( 1 ) to add a new contact : ");
            System.out.println("2- enter ( 2 ) to search a contact : ");
            System.out.println("3- enter ( 3 ) to edit a contact : ");
            System.out.println("4- enter ( 4 ) to delete a contact : ");
            input = Utility.scanner(" Please enter a number or 'q' to quit : ");
            doer(input);
        }
        while (!input.equals("q"));
    }

    private void doer(String input)
    {
        boolean detect = false;

        switch (input){
            case "1" :
                manager.addContact();
                detect = true;
                break;

            case "2" :
                manager.searchContact(Utility.scanner(" Please enter the name or phone number or address or emaile :"));
                detect = true;
                break;

            case "3" :
                manager.editContact(Utility.scanner(" Please enter the name or phone number or address or emaile :"));
                detect = true;
                break;

            case "4" :
                manager.deletContact(Utility.scanner(" Please enter the name or phone number or address or emaile :"));
                detect = true;
                break;

            case "q" :
                System.out.println(" EXIT from the program !!! ");
                detect = true;
                break;

        }

        if(detect == false){
            System.out.println(" invalid input !!!   Please enter the true value !!!!! ");
        }
    }
}

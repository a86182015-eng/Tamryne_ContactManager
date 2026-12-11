import java.util.ArrayList;

public class ContactManager
{
    private ArrayList<Contact> contacts = new ArrayList<>();

    public ContactManager(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }

    public ContactManager() {
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }

    public void addContact(){
        contacts.add(new Contact(Utility.scanner("name : "),Utility.scanner("address : "),Utility.scanner("phone number : "),Utility.scanner("emaile : ")));

        System.out.println("new contact added successfully !!! ");
    }

    public ArrayList<Contact> searchContact(String searchItem){

        ArrayList<Contact> result = new ArrayList<>();

        for (int i = 0; i < contacts.size(); i++) {
            if(contacts.get(i).getName().contains(searchItem)||
                    contacts.get(i).getAddress().contains(searchItem)||
                    contacts.get(i).getPhoneNumber().contains(searchItem)||
                    contacts.get(i).getEmail().contains(searchItem))
            {
                result.add(contacts.get(i));
            }
        }

        try {

            System.out.println(" The result : " + result);

            return result;
        }

        catch (Exception e) {
            System.out.println(" No contact found : " + e);
        }

        return result;
    }

    public void deletContact(String searcItem)
    {
        System.out.println(searchContact(searcItem));

        int Id = Integer.valueOf(Utility.scanner(" Please enter the 'id' of contact you want to delete it : "));


        int index = 0;

        for (int i = 0; i < contacts.size(); i++) {
            if(contacts.get(i).getId() == Id){
                index = i;
            }
        }

        if(contacts.get(index).getId() == Id){

            contacts.remove(index);

            System.out.println(" Delete was successfull !!!");
        }

        else{
            System.out.println(" invalid id !!! Please enter the true id !!!!! ");
        }
    }

    public void editContact(String searchItem)
    {
        System.out.println(searchContact(searchItem));

        int Id = Integer.parseInt(Utility.scanner(" Please enter the 'id' of contact you want to edit it : "));

        int index = 0;

        for (int i = 0; i < contacts.size(); i++) {
            if(contacts.get(i).getId() == Id){
                index = i;
            }
        }


        if(contacts.get(index).getId() == Id){

            contacts.set(index,new Contact(Utility.scanner(" Please enter new name : "),
                    Utility.scanner(" Please enter the new address : "),
                    Utility.scanner(" Please enter the new phone number : "),
                    Utility.scanner("Please enter the new email : ")));

            System.out.println(" The contact : " + contacts.get(index) + " is successfully edited !!! ");
        }

        else{
            System.out.println(" invalid id !!! Please enter the true id !!!!! ");
        }
    }

}

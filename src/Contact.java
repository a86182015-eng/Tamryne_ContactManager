public class Contact
{
    private static int contactCounter;

    private int id;

    private String name;

    private String address;

    private String phoneNumber;

    private String email;

    public Contact(String name, String address, String phoneNumber, String email) {
        setId(++contactCounter);
        setName(name);
        setAddress(address);
        setPhoneNumber(phoneNumber);
        setEmail(email);
    }

    public Contact() {
        this("no name given","no address given","00000000000","no email given");
    }

    private void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if(!name.isEmpty() && name != null){
        this.name = name;
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if(!address.isEmpty() && address != null){
        this.address = address;
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber.toCharArray().length == 11){
            boolean isNumber = false;

            try {

                char[] num = phoneNumber.toCharArray();

                int[] numbers = new int[num.length];

                for (int i = 0; i < num.length; i++) {
                    numbers[i] = Character.getNumericValue(num[i]);
                }

                for (int i = 0; i < 11; i++) {

                    isNumber = false;

                    for (int j = 0; j < 10; j++) {
                        isNumber = (int) numbers[i] == j;

                        if (isNumber == true) {
                            break;
                        }
                    }

                    if (isNumber == false) {
                        break;
                    }
                }

                if (isNumber == true) {
                    this.phoneNumber = phoneNumber;
                } else {
                    System.out.println(" invalid phone number !!!");
                }
            }

            catch(Exception ex){
                System.out.println(" invalid phone number !!! " + ex);
            }
        }

        else {
            System.out.println(" invalid phone number !!!");
        }

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if(!email.isEmpty() && email != null && email.contains("@google.com")){
        this.email = email;
        }
    }


    @Override
    public String toString() {
        return "Contact{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public Contact creatContact(){
        Contact c = new Contact();

        c.setName(Utility.scanner("name : "));

        c.setEmail(Utility.scanner("email : "));

        c.setPhoneNumber(Utility.scanner("phone number : "));

        c.setAddress(Utility.scanner("address : "));

        return c;
    }
}

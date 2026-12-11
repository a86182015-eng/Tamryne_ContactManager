import java.util.Scanner;

public class Utility
{
    public static String scanner(String s){
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Please enter the " + s);

        return scanner.nextLine();
    }
}

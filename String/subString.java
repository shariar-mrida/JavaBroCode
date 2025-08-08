import java.util.Scanner;

public class subString {
    public static void main(String[] args){
        //substring()=a method used to extract a portion of a string 
        // string.substring(start, end)
        Scanner scanner = new Scanner(System.in);

        String email;
        System.out.print("Enter your email : ");
        email = scanner.nextLine();
        String username = email.substring(0,email.indexOf("@"));
        String domain = email.substring(email.indexOf("@")+1);
        System.out.println(username);
        System.out.println(domain);
        scanner.close();
    }
}

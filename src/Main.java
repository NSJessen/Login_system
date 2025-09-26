import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static String[] usernames = {"Niklas", "Havre", "Ramm", "Mikkel"};
    static String[] passwords = {"Admin0", "Admin1", "Admin2", "Admin3"};
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        if (login()){
            loggedIn();
        }

    }

    public static boolean login () {
        clearConsole();
        System.out.println("Velkommen, venligst log ind\n");

        String username = null;
        String password;
        int loginAttempts = 3;
        int userIndex = -1;

        while (loginAttempts > 0) {
            if (userIndex == -1) {
                System.out.print("Indtast dit brugernavn: ");
                username = input.nextLine();
                userIndex = getUserIndex(username);

                if (userIndex == -1) {
                    loginAttempts--;
                    clearConsole();
                    if (loginAttempts == 0){
                        System.out.println("\nBrugernavn findes ikke du har ikke flere forsøg tilbage");
                        break;
                    }
                    System.out.println("\nBrugernavn findes ikke. Du har " + loginAttempts + " forsøg tilbage");
                    continue;
                }
            }

            System.out.print("Indtast din adgangskode: ");
            password = input.nextLine();


            if (password.equals(passwords[userIndex])) {
                System.out.println("\nLogin lykkedes! Velkommen tilbage, " + username);
                return true;

            } else {
                loginAttempts--;
                clearConsole();

                if (loginAttempts == 0) {
                    System.out.println("\nForkert adgangskode, du har ikke flere forsøg tilbage");
                } else {
                    System.out.println("\nForkert adgangskode. Du har " + loginAttempts + " forsøg tilbage");
                }
            }
        }
        System.out.println("Du har forsøgt at logge ind for mange gange. Adgang nægtet!");
        return false;
    }

    public static int getUserIndex(String username){
        for (int i = 0; i < usernames.length; i++){
            if (usernames[i].equals(username)){
                return i;
            }
        }
        return -1;
    }

    public static void clearConsole(){
        for (int n = 0; n < 15; n++){
            System.out.println();
        }
    }

    public static void loggedIn(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d. MMMM yyyy 'kl.' HH:mm");
        String formattedTime = now.format(formatter);
        System.out.println("Du loggede ind: " + formattedTime);
    }

}
package main;
import java.util.Scanner;
import main.LinuxInterface.LinuxInterface;
public class main {

    public static void main(String[] args) {
        LinuxInterface.banner();

        Scanner sc = new Scanner(System.in);

        while(true){

            LinuxInterface.prompt();

            String command = sc.nextLine().trim();

            if (command.equalsIgnoreCase("exit")){
                System.out.println("shutting down the vault");

                break;
            }
            if (command.equalsIgnoreCase("help")){
                showHelp();
                continue;
            }
            if (command.isEmpty()){
                continue;
            }
        }
        
    }

    private static void showHelp(){
        System.out.println();
        System.out.println("Commad Manager  ---Help system");
        System.out.println();
        System.out.println("status --To check the status of the vault");
        System.out.println("add   ---To add the file in the vault");
        System.out.println("remove  ----To remove the file form the vault");
        System.out.println("search ---To search the file in the vault");
        System.out.println("list ---To list the file in the vault");
        System.out.println("clear ---Clear the terminal");
        System.out.println("help ---Access the command palate of the vault");
        System.out.println("exit ---To exit the vault");
    }
    
}

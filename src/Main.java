import java.util.Scanner;
public class Main {
    public static void main(String[]args){

        System.out.println(" WELCOME TO BUGTRACKER");
         System.out.println(" ISSUE LOGIN BUTTON IS NOT WORKING." );
          System.out.println(" STATUS:OPEN");
          System.out.println(" ");

          System.out.println("==============================");
          System.out.println("        BUG REPORT MENU");
          System.out.println("==============================");
          System.out.println("1. Report a New Bug");
          System.out.println("2. View all Bugs");
          System.out.println("3. Update Bug Status");
          System.out.println("4. Exit");

          Scanner input = new Scanner(System.in);
          System.out.print("Enter your choice: ");
          int choice = input.nextInt();
          input.nextLine();

          if(choice == 1){
            System.out.print("Enter Bug title: ");
            String title = input.nextLine();

            System.out.print("Describe the bug: ");
            String description = input.nextLine();

            System.out.println("\nBug Reported Successfully!");
            System.out.println("Bug Title: " + title);
            System.out.println("Description: " + description);
            System.out.println("Status: OPEN");


          }

    }
    }



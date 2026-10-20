import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[]args){

        System.out.println(" WELCOME TO BUGTRACKER");
         System.out.println(" ISSUE LOGIN BUTTON IS NOT WORKING." );
          System.out.println(" STATUS:OPEN");
          System.out.println(" ");
          ArrayList<String> bugs = new ArrayList<>();

          System.out.println("==============================");
          System.out.println("        BUG REPORT MENU");
          System.out.println("==============================");
          while(true){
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

            String bug = "Title: " + title + "\nDescription: " + description + "\nStatus: OPEN";
            bugs.add(bug); 

            System.out.println("\nBug Reported Successfully!");
            System.out.println("Bug Title: " + title);
            System.out.println("Description: " + description);
            System.out.println("Status: OPEN");


          } else if(choice == 2){
            if(bugs.isEmpty()){
              System.out.println("No Bugs have been reported yet");}
            else{
              System.out.println("\n------ALL REPORTED BUGS--------");
              for(int i = 0; i<bugs.size(); i++){
                System.out.println("\nBUG ID: " + (i + 1));
                System.out.println(bugs.get(i));
              }
             }
          }
          else if(choice == 3){
            if(bugs.isEmpty()){
              System.out.println("No bugs avaialble to update");
            }
            else{
              System.out.println("Enter BUG ID: ");
              int bugID = input.nextInt();
              input.nextLine();

              if(bugID >= 1 && bugID <= bugs.size()){
                System.out.println("1. OPEN");
                System.out.println("2.FIXED");
                System.out.print("Choose new Status: ");

                int statusChoice = input.nextInt();
                input.nextLine();

                if(statusChoice == 1){
                  System.out.println("Bug status changed to OPEN.");
                } 
                else if(statusChoice == 2){
                  System.out.println("Bug status changed to FIXED.");
                }
                else{
                  System.out.println("Invalid status choice.");
                }
              }
              else{
                System.out.println("Invalid Bug ID.");
              }

            }
          }
          else if(choice == 4){
            System.out.println("Thank you for using BugTracker!");
            break;
          }
          else{
            System.out.println("Invalid choice. Please choose 1 - 4");
          }
          input.close();

    }
    }
  }



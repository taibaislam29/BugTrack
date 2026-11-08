import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class Main {
    public static void main(String[]args){

        System.out.println(" WELCOME TO BUGTRACKER");
         
          
          System.out.println(" ");
          ArrayList<String> bugs = new ArrayList<>();
          File bugFile = new File("bugs.txt");

try (Scanner fileReader = new Scanner(bugFile)) {
    while (fileReader.hasNextLine()) {
        bugs.add(fileReader.nextLine());
    }
} catch (java.io.FileNotFoundException e) {
    System.out.println("No previous bugs found. Starting fresh.");
}

          System.out.println("==============================");
          System.out.println("        BUG REPORT MENU");
          System.out.println("==============================");
           Scanner input = new Scanner(System.in);
          while(true){
          System.out.println("1. Report a New Bug");
          System.out.println("2. View all Bugs");
          System.out.println("3. Update Bug Status");
          System.out.println("4. Exit");
                    System.out.println("5. search Bug by ID");


          
          System.out.print("Enter your choice: ");
         if (!input.hasNextInt()) {
    System.out.println("Invalid input! Please enter a number from 1 to 5.");
    input.nextLine();
    continue;
}

int choice = input.nextInt();
input.nextLine();

          if(choice == 1){
            System.out.print("Enter Bug title: ");
            String title = input.nextLine();

            System.out.print("Describe the bug: ");
            String description = input.nextLine();
            System.out.println("Select Bug Priority: ");
            System.out.println("1. LOW");
            System.out.println("2. MEDIUM");
            System.out.println("3. HIGH");
            System.out.print("Enter priority: ");

            if (!input.hasNextInt()) {
    System.out.println("Invalid input! Please enter 1, 2, or 3.");
    input.nextLine();
    continue;
}

int priorityChoice = input.nextInt();
input.nextLine();
            String priority;

            if(priorityChoice == 1){
              priority = "LOW";
            }
            else if(priorityChoice == 2){
              priority = "MEDIUM";
            }
            else if(priorityChoice == 3){
              priority = "HIGH";
            }
            else{
              priority = "MEDIUM";
              System.out.println("Invalid priority. Defaulting to MEDIUM.");
            }


            String bug = "Title: " + title + "\nDescription: " + description + "\nPriority: " + priority + "\nStatus: OPEN";
            bugs.add(bug); 
            try (FileWriter writer = new FileWriter(bugFile, true)) {
    writer.write(bug.replace("\n", " | ") + System.lineSeparator());
} catch (IOException e) {
    System.out.println("Error saving bug: " + e.getMessage());
}

            System.out.println("\nBug Reported Successfully!");
            System.out.println("Bug Title: " + title);
            System.out.println("Description: " + description);
            System.out.println("Priority: " + priority);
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
              if (!input.hasNextInt()) {
    System.out.println("Invalid Bug ID! Please enter a number.");
    input.nextLine();
    continue;
}
int bugID = input.nextInt();
input.nextLine();

              if(bugID >= 1 && bugID <= bugs.size()){
                System.out.println("1. OPEN");
                System.out.println("2.FIXED");
                System.out.print("Choose new Status: ");
                if (!input.hasNextInt()) {
    System.out.println("Invalid status! Please enter 1 or 2.");
    input.nextLine();
    continue;
}

                int statusChoice = input.nextInt();
                input.nextLine();

                if(statusChoice == 1){
                  bugs.set(bugID - 1, bugs.get(bugID - 1).replace("Status: FIXED", "Status: OPEN"));
                  
                  saveBugs(bugs, bugFile);
                  System.out.println("Bug status changed to OPEN.");

                } 
                else if(statusChoice == 2){
                  bugs.set(bugID - 1, bugs.get(bugID - 1).replace("Status: OPEN", "Status: FIXED"));
                 saveBugs(bugs, bugFile);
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
          else if(choice == 5){
            if(bugs. isEmpty()){
              System.out.println("No bugs avaialble to search.");
            }
            else{
              System.out.print("Enter Bug ID to search: ");
              if (!input.hasNextInt()) {
    System.out.println("Invalid Bug ID! Please enter a number.");
    input.nextLine();
    continue;
}
              int bugID = input.nextInt();
              input.nextLine();
              if(bugID >= 1 && bugID <= bugs.size()){
                System.out.println("\n------- BUG FOUND-------");
                System.out.println("Bug ID: " + bugID);
                System.out.println(bugs.get(bugID - 1));
              }
              else{
                System.out.println("Bug Not Found. Invalid Bug ID.");
              }
            }
          }
          else{
            System.out.println("Invalid choice. Please choose 1 - 5");
          }
          

    }
    input.close();
    }
    public static void saveBugs(ArrayList<String> bugs, File bugFile) {
    try (FileWriter writer = new FileWriter(bugFile, false)) {
        for (String bug : bugs) {
           writer.write(bug.replace("\n", " | ") + System.lineSeparator());
        }
    } catch (IOException e) {
        System.out.println("Error saving bugs: " + e.getMessage());
    }
    }
}



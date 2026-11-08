import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class Main {
   static ArrayList<String> bugs = new ArrayList<>();
   static File bugFile = new File("bugs.txt");

   public static void loadBugs() {
      bugs.clear();
       try (Scanner fileReader = new Scanner(bugFile)){
         
         while (fileReader.hasNextLine()){
            bugs.add(fileReader.nextLine());
         }
       } 
       catch (java.io.FileNotFoundException e){
         System.out.println("No previous bugs found.");
       }
   }

   public static void addBug(String title, String description, String priority){
      String bug = "Title: " + title + "| Description: " + description + "| Priority: " + priority + "| Status: OPEN";
      
      bugs.add(bug);
      saveBugs();
   }

   public static void saveBugs(){
      try (FileWriter writer = new FileWriter(bugFile, false)){
         for(String bug : bugs){
            writer.write(bug + System.lineSeparator());
         }
      }
      catch(IOException e){
         System.out.println("Error Saving Bugs: " + e.getMessage());
      }
   }

   public static ArrayList<String> getBugs(){
      return bugs;
   }

   public static String searchBug(int bugID){
      if (bugID >= 1 && bugID <= bugs.size()){
         return bugs.get(bugID -1);
      }
      return null;
   }

   public static boolean updateBugStatus(int bugID, String newStatus) {
      if(bugID >= 1 && bugID <= bugs.size()) {
         String bug = bugs.get(bugID - 1);

         if(bugs.contains("Status: OPEN")){
            bug = bug.replace("Status: OPEN", "Status; " + newStatus);
         }
         else if(bugs.contains("Status: FIXED")){
            bug = bug.replace("Status: FIXED", "Status: " + newStatus);
         }
         bugs.set(bugID - 1, bug);
         saveBugs();
         return true;
      }
      return false;
   }
}
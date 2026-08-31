import java.util.Scanner;
import java.util.ArrayList;

public class NoteApp {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       ArrayList<String> notes = new ArrayList<>();

         while (true) {
              System.out.println("1. Add Note");
              System.out.println("2. View Notes");
              System.out.println("3. Exit");
              System.out.print("Choose an option: ");
              int choice = scanner.nextInt();
              scanner.nextLine(); 

              if (choice == 1) {
                System.out.print("Enter your note: ");
                String note = scanner.nextLine();
                notes.add(note);
                

                     System.out.println("Note added!");
              } else if (choice == 2) {
                System.out.println("Your Notes:");
                for (int i = 0; i < notes.size(); i++) {
                     System.out.println((i + 1) + ". " + notes.get(i));
                }
              } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
              } else {
                System.out.println("Invalid option. Please try again.");
              }
         }
       
   }
}
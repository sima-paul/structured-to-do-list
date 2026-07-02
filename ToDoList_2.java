import java.util.Scanner;
import java.util.ArrayList;

public class ToDoList_2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> topics = new ArrayList<>();
        ArrayList<Long> deadlines = new ArrayList<>();

        System.out.println("---Welcome to your to-do list. Let's create our own.---");
        System.out.println("How many topics do you want to place into your list? ->");
        int size = sc.nextInt();
        sc.nextLine();

        System.out.println("...Enter the topics now...");
        for (int i = 0; i < size; i++) {
            topics.add(sc.nextLine());
        }

        System.out.println("...So your topics are...");
        for (int i = 0; i < topics.size(); i++) {
            System.out.println((i + 1) + ". " + topics.get(i));
        }

        System.out.println("Enter the deadline now in milliseconds:");
        long deadline = sc.nextLong();
        deadlines.add(deadline);
        
        // Storing the start time of the program to track the total deadline time passed
        long startTime = System.currentTimeMillis(); 

        boolean running = true;
        while (running) {
            System.out.println("\nEnter 1 if you want to add more topics;");
            System.out.println("Enter 2 if you want to delete any topic;");
            System.out.println("Enter 3 if you want to mark your completed topics;");
            System.out.println("Enter 4 to exit program;");
            
            int choice = sc.nextInt();
            sc.nextLine(); // Clear the buffer line

            if (choice == 1) {
                System.out.println("Enter the topic name:");
                topics.add(sc.nextLine());
                
                System.out.println("Now your topics become:");
                for (int i = 0; i < topics.size(); i++) {
                    System.out.println((i + 1) + ". " + topics.get(i));
                }
            } 
            else if (choice == 2) {
                System.out.println("Which topic you want to delete...");
                System.out.println("Enter the topic number:");
                int index = sc.nextInt();
                sc.nextLine(); // Clear buffer
                
                if (index > 0 && index <= topics.size()) {
                    topics.remove(index - 1);
                    System.out.println("Final topics are:");
                    for (int i = 0; i < topics.size(); i++) {
                        System.out.println((i + 1) + ". " + topics.get(i));
                    }
                } else {
                    System.out.println("Invalid topic number!");
                }
            } 
            else if (choice == 3) {
                System.out.println("Enter how many topics you completed:");
                int n = sc.nextInt();
                sc.nextLine(); // Clear buffer
                
                int arr[] = new int[n];
                System.out.println("Enter the completed topic numbers now:");
                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }
                sc.nextLine(); // Clear buffer

                // Checking the current time vs deadline 
                long now = System.currentTimeMillis();
                long timePassed = now - startTime;

                // Checking if time spent is within your set millisecond deadline
                if (timePassed <= deadlines.get(0)) {
                    System.out.println("Congratulations! Task completed on time.");
                } else {
                    System.out.println("Deadline crossed!");
                }

                // Sorting the completed indices in descending order to avoid shift errors on deletion
                for (int i = 0; i < n; i++) {
                    for (int j = i + 1; j < n; j++) {
                        if (arr[i] < arr[j]) {
                            int store = arr[i];
                            arr[i] = arr[j];
                            arr[j] = store;
                        }
                    }
                }

                // Safely removing completed topics using the sorted input array
                System.out.println("\nProcessing completed tasks...");
                for (int i = 0; i < n; i++) {
                    int mark = arr[i] - 1; // Convert to 0-based index
                    if (mark >= 0 && mark < topics.size()) {
                        System.out.println("Completed and removing: " + topics.get(mark));
                        topics.remove(mark);
                    } else {
                        System.out.println("Invalid topic number input: " + (mark + 1));
                    }
                }

                // Displaying final remaining items 
                if (topics.isEmpty()) {
                    System.out.println("\n Congratulations! Your topics list is completely clear!");
                    running = false; // Ends the program loop automatically
                } else {
                    System.out.println("\nThe remaining topics are:");
                    for (int i = 0; i < topics.size(); i++) {
                        System.out.println((i + 1) + ". " + topics.get(i));
                    }
                }
            } 
            else if (choice == 4) {
                running = false;
                System.out.println("Exiting. Good luck with your studies!");
            } 
            else {
                System.out.println("Invalid choice selection!");
            }
        }
        sc.close();
    }
}
import java.util.Scanner;
public class Main {
    public static void main(String[] args){

        Scanner s = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int choice = 0;
        while(choice != 5){
            System.out.println("====STUDENT TASK MANAGER====");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Update Task");
            System.out.println("5. Exit");
            System.out.println("6. Search Task by ID");
            System.out.println("7. View Completed Tasks");
            System.out.println("8. View Pending Tasks");
            System.out.println("9. Filter Tasks by Priority");
            System.out.println("10. Sort Tasks by Priority");


            System.out.println("Enter your choice");
            choice = s.nextInt();
            switch (choice){


                case 1:
                    String title = readNonEmpty(s, "Enter title: ");
                    String description = readNonEmpty(s, "Enter description: ");
                    String priority = readPriority(s);
                    boolean completed = readBoolean(s);

                    Task task = new Task(title, description, priority, completed);
                    manager.addTask(task);
                    break;


                case 2:
                    System.out.println("View All Tasks");
                    manager.viewTask();
                    break;
                case 3:
                    System.out.println("Delete Task");
                    System.out.println("enter id");
                    int id = s.nextInt();
                    manager.deleteTask(id);
                    break;


                case 4:
                    System.out.print("Enter Task ID to update: ");
                    int updateId = s.nextInt();
                    s.nextLine();

                    if (manager.taskExists(updateId)) {
                        String newTitle = readNonEmpty(s, "Enter new title: ");
                        String newDescription = readNonEmpty(s, "Enter new description: ");
                        String newPriority = readPriority(s);
                        boolean newCompleted = readBoolean(s);

                        manager.updateTask(updateId, newTitle, newDescription,
                                newPriority, newCompleted);
                    } else {
                        System.out.println("Task not found!");
                    }
                    break;


                case 5:
                    System.out.println("Exit");
                    break;
                case 6:
                    System.out.print("Enter Task ID to search: ");
                    int searchId = s.nextInt();
                    s.nextLine();

                    manager.searchTask(searchId);
                    break;
                case 7:
                    manager.filterTasksByStatus(true);
                    break;

                case 8:
                    manager.filterTasksByStatus(false);
                    break;
                case 9:
                     priority = readPriority(s);
                    manager.filterTasksByPriority(priority);
                    break;
                case 10:
                    manager.sortTasksByPriority();
                    break;
                default:
                    System.out.println("enter the correct choice");
                    break;

            }
        }

    }

    private static String readNonEmpty(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = s.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    private static String readPriority(Scanner s) {
        while (true) {
            System.out.print("Enter priority (High/Medium/Low): ");
            String priority = s.nextLine().trim();

            if (priority.equalsIgnoreCase("High") ||
                    priority.equalsIgnoreCase("Medium") ||
                    priority.equalsIgnoreCase("Low")) {

                return priority.substring(0, 1).toUpperCase()
                        + priority.substring(1).toLowerCase();
            }

            System.out.println("Invalid priority! Try again.");
        }
    }

    private static boolean readBoolean(Scanner s) {
        while (true) {
            System.out.print("Is completed (true/false): ");
            String status = s.nextLine().trim();

            if (status.equalsIgnoreCase("true") ||
                    status.equalsIgnoreCase("false")) {
                return Boolean.parseBoolean(status);
            }

            System.out.println("Invalid input! Enter true or false.");
        }
    }


}

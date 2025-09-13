import java.util.Scanner;

public class TodoListApp {
    public static void main(String[] args) {
        TodoList todoList = new TodoList();
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        while (option != 5) {
            System.out.println("\n-- To-Do List Menu --");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            option = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (option) {
                case 1:
                    System.out.print("Enter task description: ");
                    String description = scanner.nextLine();
                    todoList.addTask(description);
                    break;
                case 2:
                    todoList.viewTasks();
                    break;
                case 3:
                    todoList.viewTasks();
                    System.out.print("Enter task number to update: ");
                    int taskNumber = scanner.nextInt();
                    scanner.nextLine();  // Consume newline
                    System.out.print("Enter new task description: ");
                    String newDescription = scanner.nextLine();
                    todoList.updateTask(taskNumber, newDescription);
                    break;
                case 4:
                    todoList.viewTasks();
                    System.out.print("Enter task number to delete: ");
                    int deleteTaskNumber = scanner.nextInt();
                    todoList.deleteTask(deleteTaskNumber);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }

        scanner.close();
    }
}

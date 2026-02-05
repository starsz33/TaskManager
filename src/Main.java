public class Main {
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        try {
            manager.addTask("Do assignment");
            manager.addTask("Read Java notes");
            manager.addTask("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        manager.displayTasks();
        manager.sortTasks();
        manager.searchTask("Read Java notes");
        manager.searchTask("Go shopping");
        manager.removeTask("Read Java notes");
        manager.removeTask("Sleep");
        System.out.println("Longest task: " + manager.findLongestTask());
        try {
            System.out.println("Task at index 0: " + manager.getTaskByIndex(0));
            System.out.println("Task at index 10: " + manager.getTaskByIndex(10));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index!");
        } finally {
            System.out.println("Finished retrieving tasks.");
        }
    }
}

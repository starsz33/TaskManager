
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

    public class TaskManager{

        private List<String> tasks;

        public TaskManager() {
            tasks = new ArrayList<>();
        }

        // Add task
        public void addTask(String task) {
            if (task == null || task.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid task! Task cannot be empty.");
            }
            tasks.add(task);
            System.out.println("Task added: " + task);
        }

        // Sort tasks
        public void sortTasks() {
            Collections.sort(tasks);
            System.out.println("Tasks sorted alphabetically.");
        }

        // Search task
        public int searchTask(String task) {
            int index = tasks.indexOf(task);
            if (index != -1) {
                System.out.println("Task found at index: " + index);
            } else {
                System.out.println("Task not found.");
            }
            return index;
        }

        public void removeTask(String task) {
            if (!tasks.remove(task)) {
                System.out.println("Task not found. Cannot remove.");
            } else {
                System.out.println("Task removed: " + task);
            }
        }
        public String findLongestTask() {
            if (tasks.isEmpty()) {
                return "No tasks available.";
            }

            String longest = tasks.get(0);
            for (String task : tasks) {
                if (task.length() > longest.length()) {
                    longest = task;
                }
            }
            return longest;
        }
        public String getTaskByIndex(int index) {
            return tasks.get(index);
        }


        public void displayTasks() {
            System.out.println("Tasks: " + tasks);
        }
    }




// Create a HashMap which stores Taskname as key and the Task as value.
import java.util.Scanner;

import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;

import java.util.Comparator;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class My_HashMap {
    // The Task object should have the name, description, priority and status.
    public static int HIGH = 3;
    public static int MEDIUM = 2;
    public static int LOW = 1;

    public static String COMPLETED = "Completed";
    public static String IN_PROGRESS = "In Progress";
    public static String NEW = "New";

    private String taskName;
    private String description;
    private int priority = LOW;
    private String status = NEW;

    Map<String, My_HashMap> myHashMap = new HashMap<>();

    public My_HashMap() {
    };

    public My_HashMap(String taskName, String description, int priority) {
        this.taskName = taskName;
        this.description = description;
        this.priority = priority;
    }

    public String getName() {
        return this.taskName;
    }

    public String getDescription() {
        return this.description;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getStatus() {
        return this.status;
    }

    public void setName(String name) {
        this.taskName = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(int priority) {
        if (priority > 3 || priority < 1) {
            this.priority = 1;
        }
        this.priority = priority;
    }

    public void setStatus(int status) {
        switch (status) {
            case 1:
                this.status = "New";
                break;
            case 2:
                this.status = "In Progress";
                break;
            case 3:
                this.status = "Completed";
                break;
            default:
                System.out.println("Sorry could not update status.");
        }
        // this.status = status;
    }

    // You should be able to add, view, delete and update tasks.

    public void viewTasks() {
        for (String task : myHashMap.keySet()) {
            System.out.println(task + ": " + myHashMap.get(task));
        }
    }

    public void updateTask(int idx) {

    }

    @Override
    public String toString() {
        return String.format("[ name: %s, description: %s, priority: %s, status: %s ]%n", taskName, description,
                priority,
                status);
    }

    void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println(
                        "Press 1 to create a task," +
                                "\n2 to view all the entries" +
                                "\n3 to search for entries with name" +
                                "\n4 to update the status of the task" +
                                "\n5 to delete an entry" +
                                "\n6 to sort the tasks by name" +
                                "\n7 to sort the list based on priority " +
                                "\n8 to write the tasks onto a file" +
                                "\nAny other key to exit");

                String userAction = scanner.nextLine().trim();

                if (userAction.equals("1")) {
                    System.out.println("Enter task name");
                    setName(scanner.nextLine().trim());

                    System.out.println("Enter task description");
                    setDescription(scanner.nextLine().trim());

                    System.out.println("Enter Priority - 1 Low, 2 Medium, 3 High ");

                    setPriority(Integer.parseInt(scanner.nextLine().trim()));

                    myHashMap.put(taskName, new My_HashMap(taskName, description, priority));
                    System.out.println("Task added successfully!");

                } else if (userAction.equals("2")) {
                    viewTasks();

                } else if (userAction.equals("3")) {
                    System.out.println("Enter task to search for");
                    String nameSearch = scanner.nextLine();
                    // search name
                    for (String task : myHashMap.keySet()) {
                        if (myHashMap.containsKey(nameSearch)) {
                            System.out.println(myHashMap.get(task));
                            break;
                        }
                        System.out.println("Entry not found");
                    }
                } else if (userAction.equals("4")) {
                    System.out.println("Enter the task name to update");
                    String nameSearch = scanner.nextLine();
                    if (myHashMap.containsKey(nameSearch)) {
                        System.out.println("Enter status - 1 New, 2 In Progress, 3 Completed");
                        setStatus(Integer.parseInt(scanner.nextLine()));
                        myHashMap.get(nameSearch).status = this.status;
                        System.out.println(myHashMap.get(nameSearch));
                        System.out.println("Task updated successfully!");
                    } else {
                        System.out.println("No matches found");
                    }
                } else if (userAction.equals("5")) {
                    System.out.println("Enter the task you want to delete ");

                    String name = scanner.nextLine();
                    if (myHashMap.containsKey(name)) {
                        myHashMap.remove(name);
                        System.out.println("Task has been removed successfully!");
                    } else {
                        System.out.println("Sorry, unable to remove task.");
                    }
                } else if (userAction.equals("6")) {
                    // sort by name
                    TreeMap myTreeMap = new TreeMap<String, My_HashMap>(myHashMap);
                    for (Object taskName : myTreeMap.keySet()) {
                        System.out.println(taskName + ": " + myTreeMap.get((String) taskName));
                    }

                } else if (userAction.equals("7")) {

                    // sort by priority
                    List<Map.Entry<String, My_HashMap>> list = new ArrayList<>(myHashMap.entrySet());
                    Collections.sort(list, new Comparator<Map.Entry<String, My_HashMap>>() {
                        @Override
                        public int compare(Map.Entry<String, My_HashMap> m1, Map.Entry<String, My_HashMap> m2) {
                            return Integer.compare(m2.getValue().getPriority(), m1.getValue().getPriority());
                        }
                    });
                    System.out.println("Tasks sorted by priority (High to Low):");
                    for (Map.Entry<String, My_HashMap> entry : list) {
                        System.out.println(
                                entry.getKey() + ": " +
                                        entry.getValue().getPriority());
                    }

                } else if (userAction.equals("8")) {
                    // write to file
                      try (PrintWriter writer = new PrintWriter(new FileWriter("myHashMap.txt"))) {
	                    for (String task : myHashMap.keySet()) {
	                        writer.println(task + ": " + myHashMap.get(task));
	                    }
						System.out.println("The entries are written to a file");
			        } catch (IOException e) {
			            System.err.println("Error writing to file: " + e.getMessage());
			        }
                } else {
                    break;
                }
            }

        } catch (NumberFormatException nfe) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }

}
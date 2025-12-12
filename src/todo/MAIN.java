package todo;

import java.sql.*;
import java.util.Scanner;

public class MAIN {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- To-Do List ---");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. Update Task Title");
            System.out.println("4. Delete Task");
            System.out.println("5. View All Tasks");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter numbers only.");
                continue;
            }

            switch (choice) {
                case 1: addTask(); break;
                case 2: markDone(); break;
                case 3: updateTaskTitle(); break;
                case 4: deleteTask(); break;
                case 5: viewTasks(); break;
                case 6: System.out.println("Exiting…"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // Add a new task
    static void addTask() {
        System.out.print("Enter task title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty!");
            return;
        }

        String sql = "INSERT INTO tasks (title, status) VALUES (?, 'pending')";

        try (Connection con = Db_connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Task added successfully!");
            else System.out.println("Failed to add task.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View all tasks
    static void viewTasks() {
        String sql = "SELECT * FROM tasks ORDER BY id";
        try (Connection con = Db_connect.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            int i = 1;
            boolean hasTasks = false;
            while (rs.next()) {
                hasTasks = true;
                int id = rs.getInt("id");
                String title = rs.getString("title");
                boolean done = rs.getString("status").equals("done");
                System.out.println(i + ". " + (done ? "[DONE] " : "[PENDING] ") + title + " (ID=" + id + ")");
                i++;
            }

            if (!hasTasks) System.out.println("No tasks found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Mark task as done
    static void markDone() {
        viewTasks();
        System.out.print("Enter task ID to mark done: ");
        int id;
        try { id = Integer.parseInt(sc.nextLine()); } 
        catch (Exception e) { System.out.println("Invalid number!"); return; }

        String sql = "UPDATE tasks SET status='done' WHERE id=?";
        try (Connection con = Db_connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Task marked as done!");
            else System.out.println("Task ID not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update task title
    static void updateTaskTitle() {
        viewTasks();
        System.out.print("Enter task ID to update: ");
        int id;
        try { id = Integer.parseInt(sc.nextLine()); } 
        catch (Exception e) { System.out.println("Invalid number!"); return; }

        System.out.print("Enter new title: ");
        String newTitle = sc.nextLine().trim();
        if (newTitle.isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        String sql = "UPDATE tasks SET title=? WHERE id=?";
        try (Connection con = Db_connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newTitle);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Task updated!");
            else System.out.println("Task ID not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete a task
    static void deleteTask() {
        viewTasks();
        System.out.print("Enter task ID to delete: ");
        int id;
        try { id = Integer.parseInt(sc.nextLine()); } 
        catch (Exception e) { System.out.println("Invalid number!"); return; }

        String sql = "DELETE FROM tasks WHERE id=?";
        try (Connection con = Db_connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Task deleted!");
            else System.out.println("Task ID not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

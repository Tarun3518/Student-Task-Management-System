
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskManager {



    public void addTask(Task task) {
        String sql = "INSERT INTO tasks (title, description, priority, completed) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getPriority());
            ps.setBoolean(4, task.isCompleted());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int generatedId = rs.getInt(1);
                        System.out.println("Task added successfully!");
                        System.out.println("Generated Task ID: " + generatedId);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to add task!");
            e.printStackTrace();
        }
    }




    public void viewTask() {
        String sql = "SELECT * FROM tasks";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String description = rs.getString("description");
                String priority = rs.getString("priority");
                boolean completed = rs.getBoolean("completed");

                Task task = new Task(id, title, description, priority, completed);

                task.displayTask();
                System.out.println("----------------------");

                found = true;
            }

            if (!found) {
                System.out.println("No tasks found!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to retrieve tasks!");
            e.printStackTrace();
        }
    }


    public boolean taskExists(int id) {
        String sql = "SELECT id FROM tasks WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public void deleteTask(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task deleted successfully!");
            } else {
                System.out.println("Task not found!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to delete task!");
            e.printStackTrace();
        }
    }



    public void updateTask(int id, String newTitle, String newDescription,
                           String newPriority, boolean newCompleted) {

        String sql = "UPDATE tasks SET title = ?, description = ?, priority = ?, completed = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newTitle);
            ps.setString(2, newDescription);
            ps.setString(3, newPriority);
            ps.setBoolean(4, newCompleted);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task updated successfully!");
            } else {
                System.out.println("Task not found!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to update task!");
            e.printStackTrace();
        }
    }

    public void searchTask(int id) {
        String sql = "SELECT * FROM tasks WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Task task = new Task(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("priority"),
                            rs.getBoolean("completed")
                    );

                    task.displayTask();
                } else {
                    System.out.println("Task not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to search task!");
            e.printStackTrace();
        }
    }

    public void filterTasksByStatus(boolean completed) {
        String sql = "SELECT * FROM tasks WHERE completed = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, completed);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    Task task = new Task(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("priority"),
                            rs.getBoolean("completed")
                    );

                    task.displayTask();
                    System.out.println("----------------------");
                    found = true;
                }

                if (!found) {
                    System.out.println("No matching tasks found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to filter tasks!");
            e.printStackTrace();
        }
    }

    public void filterTasksByPriority(String priority) {
        String sql = "SELECT * FROM tasks WHERE priority = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, priority);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    Task task = new Task(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("priority"),
                            rs.getBoolean("completed")
                    );

                    task.displayTask();
                    System.out.println("----------------------");
                    found = true;
                }

                if (!found) {
                    System.out.println("No matching tasks found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to filter tasks!");
            e.printStackTrace();
        }
    }
    public void sortTasksByPriority() {
        String sql = "SELECT * FROM tasks ORDER BY CASE priority " +
                "WHEN 'High' THEN 1 " +
                "WHEN 'Medium' THEN 2 " +
                "WHEN 'Low' THEN 3 END";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                Task task = new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("priority"),
                        rs.getBoolean("completed")
                );

                task.displayTask();
            }

            if (!found) {
                System.out.println("No tasks available!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to sort tasks!");
            e.printStackTrace();
        }
    }




}

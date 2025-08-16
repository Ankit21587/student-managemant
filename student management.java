import java.sql.*;
import java.util.Scanner;

public class StudentManagement {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";     // your MySQL username
    private static final String PASSWORD = "root"; // your MySQL password

    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Add Student
    private static void addStudent(Scanner sc) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            System.out.print("Enter Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Age: ");
            ps.setInt(2, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Course: ");
            ps.setString(3, sc.nextLine());

            ps.executeUpdate();
            System.out.println("✅ Student Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Students
    private static void viewStudents() {
        try (Connection conn = getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Age: %d | Course: %s\n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("course"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Student by ID
    private static void searchStudent(Scanner sc) {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Student ID to Search: ");
            int id = sc.nextInt();
            sc.nextLine();

            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.printf("Found -> ID: %d | Name: %s | Age: %d | Course: %s\n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("course"));
            } else {
                System.out.println("❌ Student Not Found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    private static void deleteStudent(Scanner sc) {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("🗑 Student Deleted Successfully!");
            else
                System.out.println("❌ Student Not Found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Main Program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> viewStudents();
                case 3 -> searchStudent(sc);
                case 4 -> deleteStudent(sc);
                case 5 -> {
                    System.out.println("👋 Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}

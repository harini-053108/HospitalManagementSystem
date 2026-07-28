import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DoctorDAO {

    // Add Doctor
    public void addDoctor(Doctor doctor) {

        String query = "INSERT INTO doctors(name, specialization, phone) VALUES (?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor Added Successfully!");
            } else {
                System.out.println("Failed to Add Doctor!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Doctor
    public void viewDoctor(Scanner scanner) {

        System.out.print("Enter Doctor ID: ");
        int id = scanner.nextInt();

        String query = "SELECT * FROM doctors WHERE doctor_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== Doctor Details ==========");
                System.out.println("Doctor ID      : " + rs.getInt("doctor_id"));
                System.out.println("Name           : " + rs.getString("name"));
                System.out.println("Specialization : " + rs.getString("specialization"));
                System.out.println("Phone          : " + rs.getString("phone"));

            } else {

                System.out.println("Doctor not found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Doctor
    public void updateDoctor(Scanner scanner) {

        System.out.print("Enter Doctor ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Specialization: ");
        String specialization = scanner.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = scanner.nextLine();

        String query = "UPDATE doctors SET name = ?, specialization = ?, phone = ? WHERE doctor_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor Updated Successfully!");
            } else {
                System.out.println("Doctor ID not found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Doctor
    public void deleteDoctor(Scanner scanner) {

        System.out.print("Enter Doctor ID to Delete: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM doctors WHERE doctor_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor Deleted Successfully!");
            } else {
                System.out.println("Doctor ID not found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

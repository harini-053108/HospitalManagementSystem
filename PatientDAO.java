import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PatientDAO {

    // Add Patient
    public void addPatient(Patient patient) {

        String query = "INSERT INTO patients(name, age, gender, phone) VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Added Successfully!");
            } else {
                System.out.println("Failed to Add Patient!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Patient
    public void viewPatient(Scanner scanner) {

        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();

        String query = "SELECT * FROM patients WHERE patient_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== Patient Details ==========");
                System.out.println("Patient ID : " + rs.getInt("patient_id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Age        : " + rs.getInt("age"));
                System.out.println("Gender     : " + rs.getString("gender"));
                System.out.println("Phone      : " + rs.getString("phone"));

            } else {

                System.out.println("Patient not found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Patient
    public void updatePatient(Scanner scanner) {

        System.out.print("Enter Patient ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = scanner.nextLine();

        String query = "UPDATE patients SET name=?, age=?, gender=?, phone=? WHERE patient_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Patient Updated Successfully!");

            } else {

                System.out.println("Patient ID not found!");

            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Patient
    public void deletePatient(Scanner scanner) {

        System.out.print("Enter Patient ID to Delete: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM patients WHERE patient_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Patient Deleted Successfully!");

            } else {

                System.out.println("Patient ID not found!");

            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

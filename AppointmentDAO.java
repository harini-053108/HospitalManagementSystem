import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AppointmentDAO {

    // Book Appointment
    public void bookAppointment(Appointment appointment) {

        String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setString(3, appointment.getAppointmentDate());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Booked Successfully!");
            } else {
                System.out.println("Failed to Book Appointment!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Appointment
    public void viewAppointment(Scanner scanner) {

        System.out.print("Enter Appointment ID: ");
        int id = scanner.nextInt();

        String query = "SELECT * FROM appointments WHERE appointment_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== Appointment Details ==========");
                System.out.println("Appointment ID : " + rs.getInt("appointment_id"));
                System.out.println("Patient ID     : " + rs.getInt("patient_id"));
                System.out.println("Doctor ID      : " + rs.getInt("doctor_id"));
                System.out.println("Date           : " + rs.getString("appointment_date"));

            } else {

                System.out.println("Appointment not found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Cancel Appointment
    public void cancelAppointment(Scanner scanner) {

        System.out.print("Enter Appointment ID to Cancel: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM appointments WHERE appointment_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Cancelled Successfully!");
            } else {
                System.out.println("Appointment ID not found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

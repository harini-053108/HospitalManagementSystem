import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();
        DoctorDAO doctorDAO = new DoctorDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        while (true) {

            System.out.println("\n========== Hospital Management System ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Add Doctor");
            System.out.println("6. View Doctor");
            System.out.println("7. Update Doctor");
            System.out.println("8. Delete Doctor");
            System.out.println("9. Book Appointment");
            System.out.println("10. View Appointment");
            System.out.println("11. Cancel Appointment");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = scanner.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine();

                    Patient patient = new Patient(0, name, age, gender, phone);
                    dao.addPatient(patient);
                    break;

                case 2:
                    dao.viewPatient(scanner);
                    break;

                case 3:
                    dao.updatePatient(scanner);
                    break;

                case 4:
                    dao.deletePatient(scanner);
                    break;
                case 5:

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = scanner.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = scanner.nextLine();

                    System.out.print("Enter Phone: ");
                    String doctorPhone = scanner.nextLine();

                    Doctor doctor = new Doctor(0, doctorName, specialization, doctorPhone);

                    doctorDAO.addDoctor(doctor);
                    break;

                case 6:
                    doctorDAO.viewDoctor(scanner);
                    break;

                case 7:
                    doctorDAO.updateDoctor(scanner);
                    break;

                case 8:
                    doctorDAO.deleteDoctor(scanner);
                    break;

                case 9:
    

                    System.out.print("Enter Patient ID: ");
                    int patientId = scanner.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int doctorId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();

                    Appointment appointment = new Appointment(0, patientId, doctorId, date);

                    appointmentDAO.bookAppointment(appointment);
                    break;

                case 10:
                    appointmentDAO.viewAppointment(scanner);
                    break;

                case 11:
                    appointmentDAO.cancelAppointment(scanner);
                    break;

                case 12:
                    System.out.println("Thank You!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
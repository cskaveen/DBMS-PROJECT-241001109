package hospital;

import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Hospital Appointment Calendar ===");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctors");
            System.out.println("3. Add Patient");
            System.out.println("4. View Patients");
            System.out.println("5. Delete Patient");
            System.out.println("6. Add Appointment");
            System.out.println("7. View Appointments");
            System.out.println("8. Delete Appointment");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Doctor Name: ");
                    String dName = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();
                    DoctorDAO.addDoctor(dName, spec);
                    break;

                case 2:
                    List<String> docs = DoctorDAO.getDoctors();
                    System.out.println("\n--- Doctors ---");
                    docs.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Patient Name: ");
                    String pName = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    Patient p = new Patient(pName, age, gender);
                    if (PatientDAO.addPatient(p)) {
                        System.out.println("✅ Patient added. ID: " + p.getPatientId());
                    } else {
                        System.out.println("❌ Failed to add patient.");
                    }
                    break;

                case 4:
                    List<Patient> patients = PatientDAO.getPatients();
                    System.out.println("\n--- Patients ---");
                    patients.forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Enter Patient ID to delete: ");
                    int idToDelete = Integer.parseInt(sc.nextLine());
                    if (PatientDAO.deletePatient(idToDelete)) {
                        System.out.println("✅ Patient deleted.");
                    } else {
                        System.out.println("❌ Could not delete (ID may not exist).");
                    }
                    break;

                case 6:
                    System.out.print("Enter Doctor ID: ");
                    int doctorId = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Patient ID: ");
                    int patientId = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    Date date = Date.valueOf(sc.nextLine());
                    System.out.print("Enter Time (HH:MM:SS): ");
                    Time time = Time.valueOf(sc.nextLine());
                    Appointment appointment = new Appointment(doctorId, patientId, date, time);
                    AppointmentDAO.addAppointment(appointment);
                    break;

                case 7:
                    List<Appointment> appointments = AppointmentDAO.getAppointments();
                    System.out.println("\n--- Appointments ---");
                    appointments.forEach(System.out::println);
                    break;

                case 8:
                    System.out.print("Enter Appointment ID to delete: ");
                    int appId = Integer.parseInt(sc.nextLine());
                    if (AppointmentDAO.deleteAppointment(appId)) {
                        System.out.println("✅ Appointment deleted.");
                    } else {
                        System.out.println("❌ Could not delete (ID may not exist).");
                    }
                    break;

                case 9:
                    System.out.println("👋 Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
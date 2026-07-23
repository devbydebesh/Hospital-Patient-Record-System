import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database Connection Failed!");
            return;
        } else {
            System.out.println("Database Connected Successfully!");
        }

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {

            System.out.println("\n======================================");
            System.out.println(" HOSPITAL PATIENT RECORD SYSTEM ");
            System.out.println("======================================");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient By ID");
            System.out.println("4. Update Medical History");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    Patient patient = new Patient();

                    System.out.print("Enter Name : ");
                    patient.setName(sc.nextLine());

                    System.out.print("Enter Age : ");
                    patient.setAge(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Gender : ");
                    patient.setGender(sc.nextLine());

                    System.out.print("Enter Disease : ");
                    patient.setDisease(sc.nextLine());

                    System.out.print("Enter Medical History : ");
                    patient.setMedicalHistory(sc.nextLine());

                    dao.addPatient(patient);
                    break;

                case 2:

                    dao.viewPatients();
                    break;

                case 3:

                    System.out.print("Enter Patient ID : ");
                    int id = sc.nextInt();

                    dao.searchPatient(id);
                    break;

                case 4:

                    System.out.print("Enter Patient ID : ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Medical History : ");
                    String history = sc.nextLine();

                    dao.updateHistory(updateId, history);
                    break;

                case 5:

                    System.out.print("Enter Patient ID : ");
                    int deleteId = sc.nextInt();

                    dao.deletePatient(deleteId);
                    break;

                case 6:

                    System.out.println("Thank You!");
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}
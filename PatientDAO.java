import java.sql.*;

public class PatientDAO {

    Connection con = DBConnection.getConnection();

    // Add Patient
    public void addPatient(Patient patient) {

        try {

            String sql = "INSERT INTO patients(name,age,gender,disease,medical_history) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getDisease());
            ps.setString(5, patient.getMedicalHistory());

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("\nPatient Added Successfully.\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // View All Patients
    public void viewPatients() {

        try {

            String sql = "SELECT * FROM patients";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println("-------------------------------------");
                System.out.println("Patient ID : " + rs.getInt("id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Age        : " + rs.getInt("age"));
                System.out.println("Gender     : " + rs.getString("gender"));
                System.out.println("Disease    : " + rs.getString("disease"));
                System.out.println("History    : " + rs.getString("medical_history"));
                System.out.println("-------------------------------------");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Search Patient
    public void searchPatient(int id) {

        try {

            String sql = "SELECT * FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nPatient Found\n");

                System.out.println("Patient ID : " + rs.getInt("id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Age        : " + rs.getInt("age"));
                System.out.println("Gender     : " + rs.getString("gender"));
                System.out.println("Disease    : " + rs.getString("disease"));
                System.out.println("History    : " + rs.getString("medical_history"));

            } else {

                System.out.println("\nPatient Not Found.\n");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Update Medical History
    public void updateHistory(int id, String history) {

        try {

            String sql = "UPDATE patients SET medical_history=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, history);
            ps.setInt(2, id);

            int row = ps.executeUpdate();

            if (row > 0)
                System.out.println("\nMedical History Updated.\n");
            else
                System.out.println("\nPatient Not Found.\n");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Patient
    public void deletePatient(int id) {

        try {

            String sql = "DELETE FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if (row > 0)
                System.out.println("\nPatient Deleted Successfully.\n");
            else
                System.out.println("\nPatient Not Found.\n");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}

import java.sql.Connection;
import java.sql.PreparedStatement;

public class dao {

    public static void create() {

        Connection con = DBConnection.getConnection();

        try {

            PreparedStatement ps = con.prepareStatement(
                "create table patient(" +
                "patient_id number(5) primary key, " +
                "patient_name varchar2(100) not null, " +
                "email varchar2(100), " +
                "phone varchar2(15), " +
                "gender varchar2(10), " +
                "dob date, " +
                "blood_group varchar2(5), " +
                "address varchar2(200), " +
                "disease varchar2(150), " +
                "doctor_name varchar2(100), " +
                "department varchar2(50), " +
                "admission_date date)"
            );

            int result = ps.executeUpdate();

            System.out.println(result);

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }

    public static boolean insert(
        String patient_id,
        String patient_name,
        String email,
        String phone,
        String gender,
        String dob,
        String blood_group,
        String address,
        String disease,
        String doctor_name,
        String department,
        String admission_date) {

        Connection con = DBConnection.getConnection();

        try {

            PreparedStatement ps = con.prepareStatement(
                "insert into patient values(?,?,?,?,?,?,?,?,?,?,?,?)"
            );

            ps.setInt(1, Integer.parseInt(patient_id));
            ps.setString(2, patient_name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, gender);

            if (dob == null || dob.isEmpty()) {
                ps.setNull(6, java.sql.Types.DATE);
            } else {
                ps.setDate(6, java.sql.Date.valueOf(dob));
            }

            ps.setString(7, blood_group);
            ps.setString(8, address);
            ps.setString(9, disease);
            ps.setString(10, doctor_name);
            ps.setString(11, department);

            if (admission_date == null || admission_date.isEmpty()) {
                ps.setNull(12, java.sql.Types.DATE);
            } else {
                ps.setDate(12, java.sql.Date.valueOf(admission_date));
            }

            int result = ps.executeUpdate();

            if (result > 0) {

                con.close();

                return true;

            }

        }

        catch (Exception e) {

            System.out.println(e);

        }

        return false;

    }

}

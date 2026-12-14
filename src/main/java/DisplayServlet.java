
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DisplayServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        Connection con = DBConnection.getConnection();

        try {

            PreparedStatement ps = con.prepareStatement(
                "select * from patient order by patient_id"
            );

            ResultSet rs = ps.executeQuery();

            ArrayList<ArrayList<String>> patients = new ArrayList<ArrayList<String>>();

            while (rs.next()) {

                ArrayList<String> patient = new ArrayList<String>();

                patient.add(rs.getString("patient_id"));
                patient.add(rs.getString("patient_name"));
                patient.add(rs.getString("email"));
                patient.add(rs.getString("phone"));
                patient.add(rs.getString("gender"));
                patient.add(rs.getString("dob"));
                patient.add(rs.getString("blood_group"));
                patient.add(rs.getString("address"));
                patient.add(rs.getString("disease"));
                patient.add(rs.getString("doctor_name"));
                patient.add(rs.getString("department"));
                patient.add(rs.getString("admission_date"));

                patients.add(patient);

            }

            req.setAttribute("patients", patients);

            RequestDispatcher rd = req.getRequestDispatcher("display.jsp");

            try {
                rd.forward(req, res);
            }
            catch (Exception e) {
                System.out.println(e);
            }

            con.close();

        }

        catch (Exception e) {

            System.out.println(e);
            res.getWriter().println("Unable to retrieve patient records.");

        }

    }

}

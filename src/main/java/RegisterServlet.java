
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");

        String patient_id = req.getParameter("patient_id");
        String patient_name = req.getParameter("patient_name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String gender = req.getParameter("gender");
        String dob = req.getParameter("dob");
        String blood_group = req.getParameter("blood_group");
        String address = req.getParameter("address");
        String disease = req.getParameter("disease");
        String doctor_name = req.getParameter("doctor_name");
        String department = req.getParameter("department");
        String admission_date = req.getParameter("admission_date");

        PrintWriter out = res.getWriter();

        dao.create();

        if (dao.insert(patient_id, patient_name, email, phone,
                gender, dob, blood_group, address, disease,
                doctor_name, department, admission_date)) {

            out.println("<h2>Patient Registered Successfully!</h2>");

        } else {

            out.println("<h2>Patient Registration Unsuccessful!</h2>");

        }

    }

}

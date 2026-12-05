package com.medipulse.servlet;

import com.medipulse.dao.AppointmentDAO;
import com.medipulse.exception.MediPulseException;
import com.medipulse.model.Appointment;
import com.medipulse.util.CsvUtil;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Extra feature: admin downloads all appointments as a CSV file. */
@WebServlet("/admin/export")
public class ExportServlet extends BaseServlet {
    private final AppointmentDAO dao = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        List<Appointment> list;
        try {
            list = dao.findAll();
        } catch (MediPulseException e) {
            flashErr(req, e.getMessage());
            redirect(req, res, "/admin");
            return;
        }
        res.setContentType("text/csv;charset=UTF-8");
        res.setHeader("Content-Disposition", "attachment; filename=appointments.csv");
        PrintWriter out = res.getWriter();
        out.println("ID,Patient,Doctor,Date,Time,Status,Notes");
        for (Appointment a : list) {
            out.println(String.join(",", String.valueOf(a.getId()), CsvUtil.escape(a.getPatientName()),
                    CsvUtil.escape(a.getDoctorName()), a.getDate(), a.getTime(), a.getStatus(),
                    CsvUtil.escape(a.getNotes())));
        }
        out.flush();
    }
}

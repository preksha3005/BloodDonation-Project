package com.servlet;

import com.dao.BloodDonorDao;
import com.dao.BloodDonorDaoImpl;
import com.model.BloodDonorDetails;
import com.model.BloodUsers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/DonorProfileServlet")
public class DonorProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String bloodGroup = req.getParameter("bloodGroup");
        String location = req.getParameter("location");
        String availability = req.getParameter("availability");

        HttpSession session = req.getSession(false);
        BloodUsers user = (BloodUsers) session.getAttribute("loggedInUser");
        if (user == null) {
            resp.sendRedirect("login.html");
            return;
        }



        BloodDonorDao bloodDonorDao = new BloodDonorDaoImpl();
        int res=0;
        res=bloodDonorDao.addDonorDetails(new BloodDonorDetails(user.getUserId(),bloodGroup,location,availability));
        out.println(res + " donor details added");
        BloodDonorDetails updatedDonor = bloodDonorDao.getDonorById(user.getUserId());

        if (updatedDonor != null) {
            session.setAttribute("donorDetails", updatedDonor);
        }
        req.getRequestDispatcher("donorHome.jsp").forward(req, resp);
    }
}

package com.servlet;

import com.dao.BloodDonorDao;
import com.dao.BloodDonorDaoImpl;
import com.dao.BloodUsersDao;
import com.dao.BloodUsersDaoImpl;
import com.model.BloodDonorDetails;
import com.model.BloodUsers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        HttpSession session = req.getSession(true);

//        TODO: Login-> Save user in session

        if (email == null || password == null ||
                email.isBlank() || password.isBlank()) {
            resp.sendRedirect("http://localhost:8080/BloodDonationProject/index.html");
            return;
        }

        BloodUsersDao bloodUsersDao = new BloodUsersDaoImpl();
        int res = bloodUsersDao.loginUser(email, password);

        if (res > 0) {
            // Login success — create full user object
            BloodUsers user = bloodUsersDao.getUserById(res);


            session.setAttribute("loggedInUser", user);
            // Redirect to home or forward
//            req.getRequestDispatcher("/home.jsp").forward(req, resp);
            String role = bloodUsersDao.getRoleById(res);
            user.setRole(role);

            if (role.equalsIgnoreCase("donor")) {
                BloodDonorDao bloodDonorDao = new BloodDonorDaoImpl();
                BloodDonorDetails donorDetails = bloodDonorDao.getDonorById(res);
                if (donorDetails != null) {
                    session.setAttribute("donorDetails", donorDetails);
                } else {
                    session.removeAttribute("donorDetails"); // Make sure it's not stale
                }
                resp.sendRedirect("donorHome.jsp");
            } else if (role.equalsIgnoreCase("recipient")) {
                resp.sendRedirect("recipientHome.jsp");
            } else if(role.equalsIgnoreCase("admin")){
                resp.sendRedirect("adminHome.jsp");
            }
            else {
                out.println("Unknown role: " + role);
            }

        } else {
            out.println("Invalid credentials");
        }
    }
}

package com.servlet;

import com.dao.BloodUsersDao;
import com.dao.BloodUsersDaoImpl;
import com.model.BloodUsers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String role = req.getParameter("role");
//        out.println("<h1>Welcome, " + username + "</h1>");
        BloodUsersDao bloodUsersDao = new BloodUsersDaoImpl();
        int res = 0;
        res = bloodUsersDao.registerUser(new BloodUsers(1, name, email, password, role));
        out.println(res + " user inserted");

        req.getRequestDispatcher("/login.html").forward(req, resp);
    }

}

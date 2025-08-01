package com.servlet;

import com.model.BloodRequests;
import com.dao.BloodRequestsDao;
import com.dao.BloodRequestsDaoImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/UpdateStatusServlet")
public class UpdateStatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int requestId = Integer.parseInt(req.getParameter("requestId"));
        String status = req.getParameter("status");
        BloodRequestsDao bloodRequestsDao = new BloodRequestsDaoImpl();
        int update = 0;
        update = bloodRequestsDao.updateRequestStatus(requestId, status);
        String msg = "";
        if (update > 0) {
            msg = "Status successfully updated";
        } else {
            msg = "Error updating status";
        }
        req.setAttribute("msg",msg);
        req.getRequestDispatcher("/statusUpdateResult.jsp").forward(req,resp);
    }
}

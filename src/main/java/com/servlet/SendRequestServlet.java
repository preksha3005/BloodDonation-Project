package com.servlet;

import com.dao.BloodRequestsDao;
import com.dao.BloodRequestsDaoImpl;
import com.model.BloodRequests;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SendRequestServlet")
public class SendRequestServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String msg="";
        int donorId = Integer.parseInt(req.getParameter("donorId"));
        int recipientId = Integer.parseInt(req.getParameter("recipientId"));

        BloodRequests bloodRequests = new BloodRequests();
        bloodRequests.setDonorId(donorId);
        bloodRequests.setRecipientId(recipientId);
        bloodRequests.setRequestDate(new java.sql.Date(System.currentTimeMillis()));

        BloodRequestsDao bloodRequestsDao = new BloodRequestsDaoImpl();
        int res=0;
        res=bloodRequestsDao.addRequest(bloodRequests);

        if(res>0){
            msg = "Blood request sent successfully!";
        }
        else{
            msg = "Blood request not sent";
        }

        req.setAttribute("msg",msg);
        req.getRequestDispatcher("/requestSentResult.jsp").forward(req, resp);
    }
}

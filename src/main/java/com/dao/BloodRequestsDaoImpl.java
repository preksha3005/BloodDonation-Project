package com.dao;

import com.dto.AllRequestDTO;
import com.dto.RequestFromRecipient;
import com.dto.RequestsOfRecipient;
import com.model.BloodRequests;
import com.util.DBUtil;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BloodRequestsDaoImpl implements BloodRequestsDao {
    @Override
    public int addRequest(BloodRequests request) {
        int res = 0;
        try {
            String sql = "Insert into BloodRequests (RECIPIENTID, DONORID, REQUESTDATE, STATUS) VALUES (?,?,?,'PENDING')";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, request.getRecipientId());
            preparedStatement.setInt(2, request.getDonorId());
            preparedStatement.setDate(3, (Date) request.getRequestDate());
            res = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    @Override
    public List<RequestFromRecipient> getRequestByDonorId(int donorId) {
        List<RequestFromRecipient> reqDonorList = new ArrayList<>();
        try {
            String sql = "SELECT u.USERID as recipientId," +
                    " u.name as recipientName," +
                    " u.email as recipientEmail," +
                    " r.requestId, r.requestDate as reqDate," +
                    " r.status" +
                    " from BLOODREQUESTS r JOIN BLOODUSERS u" +
                    " ON r.recipientId=u.USERID WHERE DONORID=?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, donorId);
            ResultSet res;
            res = preparedStatement.executeQuery();
            while (res.next()) {
                RequestFromRecipient requestFromRecipient = new RequestFromRecipient();
                requestFromRecipient.setRecipientId(res.getInt("recipientId"));
                requestFromRecipient.setRecipientName(res.getString("recipientName"));
                requestFromRecipient.setRecipientEmail(res.getString("recipientEmail"));
                requestFromRecipient.setRequestId(res.getInt("requestId"));
                requestFromRecipient.setReqDate(res.getDate("reqDate"));
                requestFromRecipient.setStatus(res.getString("status"));

                reqDonorList.add(requestFromRecipient);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return reqDonorList;
    }

    @Override
    public List<RequestsOfRecipient> getRequestByRecipientId(int recipientId) {
        List<RequestsOfRecipient> reqDonorList = new ArrayList<>();
        try {
            String sql = "SELECT d.DONORID, u.name as DonorName, u.email as DonorEmail, d.BLOODGROUP, d.LOCATION, r.REQUESTDATE, r.STATUS" +
                    " FROM BLOODREQUESTS r" +
                    " JOIN BLOODDONORDETAILS d on r.DONORID = d.DONORID" +
                    " JOIN BLOODUSERS u on d.DONORID = u.USERID" +
                    " WHERE r.RECIPIENTID=?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, recipientId);
            ResultSet res;
            res = preparedStatement.executeQuery();
            while (res.next()) {
                RequestsOfRecipient bloodReq = new RequestsOfRecipient();
                bloodReq.setDonorId(res.getInt("DONORID"));
                bloodReq.setDonorName(res.getString("DONORNAME"));
                bloodReq.setDonorEmail(res.getString("DONOREMAIL"));
                bloodReq.setBloodGroup(res.getString("BLOODGROUP"));
                bloodReq.setLocation(res.getString("LOCATION"));
                bloodReq.setRequestDate(res.getDate("REQUESTDATE"));
                bloodReq.setStatus(res.getString("STATUS"));
                reqDonorList.add(bloodReq);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return reqDonorList;
    }

    @Override
    public List<AllRequestDTO> getAllRequests() {
        List<AllRequestDTO> reqDonorList = new ArrayList<>();
        try {
            String sql = "SELECT r.requestId, ru.USERID as recipientId, ru.name as recipientName, " +
                    " d.DONORID, du.name as donorName, d.bloodGroup, d.location, " +
                    " r.requestDate " +
                    " from BLOODREQUESTS r" +
                    " JOIN BLOODUSERS ru on r.RECIPIENTID = ru.USERID" +
                    " JOIN BLOODUSERS du on r.DONORID = du.USERID" +
                    " JOIN BLOODDONORDETAILS d ON d.DONORID = r.DONORID";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            ResultSet res;
            res = preparedStatement.executeQuery();
            while (res.next()) {
                AllRequestDTO bloodReq = new AllRequestDTO();
                bloodReq.setRequestId(res.getInt("REQUESTID"));
                bloodReq.setRecipientId(res.getInt("RECIPIENTID"));
                bloodReq.setRecipientName(res.getString("RECIPIENTNAME"));
                bloodReq.setDonorId(res.getInt("DONORID"));
                bloodReq.setDonorName(res.getString("donorName"));
                bloodReq.setBloodGroup(res.getString("bloodGroup"));
                bloodReq.setLocation(res.getString("location"));
                bloodReq.setRequestDate(res.getDate("REQUESTDATE"));
                reqDonorList.add(bloodReq);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return reqDonorList;
    }

    public int getRequestCount() {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM BLOODREQUESTS";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            ResultSet res;
            res = preparedStatement.executeQuery();
            if (res.next()) {
                count = res.getInt(1);
            }
            return count;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateRequestStatus(int requestId, String status) {
        try {
            String sql = "Update BLOODREQUESTS SET STATUS=? WHERE REQUESTID=?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1,status);
            preparedStatement.setInt(2,requestId);
            int res=0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

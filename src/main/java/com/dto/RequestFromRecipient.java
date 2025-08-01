package com.dto;

import java.util.Date;

public class RequestFromRecipient {
    //user table
    private int recipientId;
    private String recipientName;
    private String recipientEmail;

    //request table
    private int requestId;
    private Date reqDate;
    private String status;

    public RequestFromRecipient() {
    }

    public RequestFromRecipient(int recipientId, String recipientName, String recipientEmail, int requestId, Date reqDate, String status) {
        this.recipientId = recipientId;
        this.recipientName = recipientName;
        this.recipientEmail = recipientEmail;
        this.requestId = requestId;
        this.reqDate = reqDate;
        this.status = status;
    }

    public int getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(int recipientId) {
        this.recipientId = recipientId;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getRecipientEmail() {
        return recipientEmail;
    }

    public void setRecipientEmail(String recipientEmail) {
        this.recipientEmail = recipientEmail;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public Date getReqDate() {
        return reqDate;
    }

    public void setReqDate(Date reqDate) {
        this.reqDate = reqDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "RequestFromRecipient{" +
                "recipientId=" + recipientId +
                ", recipientName='" + recipientName + '\'' +
                ", recipientEmail='" + recipientEmail + '\'' +
                ", requestId=" + requestId +
                ", reqDate=" + reqDate +
                ", status='" + status + '\'' +
                '}';
    }
}

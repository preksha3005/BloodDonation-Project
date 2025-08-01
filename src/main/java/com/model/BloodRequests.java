package com.model;

import java.util.Date;

public class BloodRequests {
    private int requestId;
    private int recipientId;
    private int donorId;
    private Date requestDate;
    private String status;

    public BloodRequests() {
    }

    public BloodRequests(int requestId, int recipientId, int donorId, Date requestDate) {
        this.requestId = requestId;
        this.recipientId = recipientId;
        this.donorId = donorId;
        this.requestDate = requestDate;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public int getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(int recipientId) {
        this.recipientId = recipientId;
    }

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "BloodRequests{" +
                "requestId=" + requestId +
                ", recipientId=" + recipientId +
                ", donorId=" + donorId +
                ", requestDate=" + requestDate +
                ", status='" + status + '\'' +
                '}';
    }
}

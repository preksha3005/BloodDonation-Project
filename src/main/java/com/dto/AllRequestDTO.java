package com.dto;

import java.util.Date;

public class AllRequestDTO {
    //Request table
    private int requestId;
    private Date requestDate;

    //user table
    private int recipientId;
    private String recipientName;
    private String donorName;

    //donor table
    private int donorId;
    private String bloodGroup;
    private String location;

    public AllRequestDTO() {
    }

    public AllRequestDTO(int requestId, int recipientId, String recipientName, int donorId, String donorName, String bloodGroup, String location, Date requestDate) {
        this.requestId = requestId;
        this.recipientId = recipientId;
        this.recipientName = recipientName;
        this.donorId = donorId;
        this.donorName = donorName;
        this.bloodGroup = bloodGroup;
        this.location = location;
        this.requestDate = requestDate;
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

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    @Override
    public String toString() {
        return "AllRequestDTO{" +
                "requestId=" + requestId +
                ", recipientId=" + recipientId +
                ", recipientName='" + recipientName + '\'' +
                ", donorId=" + donorId +
                ", donorName='" + donorName + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", location='" + location + '\'' +
                ", requestDate=" + requestDate +
                '}';
    }
}

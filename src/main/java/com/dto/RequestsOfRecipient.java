package com.dto;

import java.util.Date;

public class RequestsOfRecipient {
    //DONOR TABLE
    private int donorId;
    private String bloodGroup;
    private String location;

    //USER TABLE
    private String donorName;
    private String donorEmail;

    //REQUEST TABLE
    private Date requestDate;
    private String status;

    public RequestsOfRecipient() {
    }

    public RequestsOfRecipient(int donorId, String donorName, String donorEmail, String bloodGroup, String location, Date requestDate) {
        this.donorId = donorId;
        this.donorName = donorName;
        this.donorEmail = donorEmail;
        this.bloodGroup = bloodGroup;
        this.location = location;
        this.requestDate = requestDate;
        this.status = status;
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

    public String getDonorEmail() {
        return donorEmail;
    }

    public void setDonorEmail(String donorEmail) {
        this.donorEmail = donorEmail;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "RequestsOfRecipient{" +
                "donorId=" + donorId +
                ", donorName='" + donorName + '\'' +
                ", donorEmail='" + donorEmail + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", location='" + location + '\'' +
                ", requestDate=" + requestDate +
                ", status='" + status + '\'' +
                '}';
    }
}

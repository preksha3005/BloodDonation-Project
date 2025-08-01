package com.dto;

public class SearchDonorDTO {
    //donor table
    private int donorId;
    private String bloodGroup;
    private String location;
    private String availability;

    //user table
    private String donorName;

    public SearchDonorDTO() {
    }

    public SearchDonorDTO(int donorId, String donorName, String bloodGroup, String location, String availability) {
        this.donorId = donorId;
        this.donorName = donorName;
        this.bloodGroup = bloodGroup;
        this.location = location;
        this.availability = availability;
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

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return "SearchDonorDTO{" +
                "donorId=" + donorId +
                ", donorName='" + donorName + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", location='" + location + '\'' +
                ", availability='" + availability + '\'' +
                '}';
    }
}

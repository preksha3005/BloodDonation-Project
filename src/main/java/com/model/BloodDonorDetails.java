package com.model;

public class BloodDonorDetails {
    private int donorId;
    private String bloodGroup;
    private String location;
    private String availability;

    public BloodDonorDetails() {
    }

    public BloodDonorDetails(int donorId, String bloodGroup, String location, String availability) {
        this.donorId = donorId;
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
        return "BloodDonorDetails{" +
                "donorId=" + donorId +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", location='" + location + '\'' +
                ", availability='" + availability + '\'' +
                '}';
    }
}

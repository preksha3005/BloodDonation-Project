package com.dao;

import com.dto.SearchDonorDTO;
import com.model.BloodDonorDetails;
import com.util.DBUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BloodDonorDaoImpl implements BloodDonorDao {
    @Override
    public int addDonorDetails(BloodDonorDetails donor) {
        try {
            String sql = "INSERT INTO BLOODDONORDETAILS (donorId,bloodgroup,location,AVAILABILITY) VALUES (?,?,?,?)";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, donor.getDonorId());
            preparedStatement.setString(2, donor.getBloodGroup());
            preparedStatement.setString(3, donor.getLocation());
            preparedStatement.setString(4, donor.getAvailability());
            int res = 0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public BloodDonorDetails getDonorById(int donorId) {
        BloodDonorDetails donor = null;
        try {
            String sql = "SELECT * FROM BLOODDONORDETAILS WHERE DONORID=?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, donorId);
            ResultSet res;
            res = preparedStatement.executeQuery();
            if (res.next()) {
                donor = new BloodDonorDetails();
                donor.setDonorId(res.getInt("donorid"));
                donor.setBloodGroup(res.getString("bloodgroup"));
                donor.setLocation(res.getString("location"));
                donor.setAvailability(res.getString("AVAILABILITY"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return donor;
    }

    @Override
    public List<SearchDonorDTO> searchDonor(String bloodGroup, String location) {

        List<SearchDonorDTO> donorsList = new ArrayList<>();
        try {
            String sql = "SELECT d.donorId, u.name as donorName, d.bloodGroup, d.location, d.availability" +
                    " FROM BLOODDONORDETAILS d" +
                    " JOIN BLOODUSERS u ON d.donorId = u.userId" +
                    " WHERE BLOODGROUP = ? AND LOCATION = ?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, bloodGroup);
            preparedStatement.setString(2, location);
            ResultSet res;
            res = preparedStatement.executeQuery();
            if (res.next()) {
                SearchDonorDTO donor = new SearchDonorDTO();
                donor.setDonorId(res.getInt("donorId"));
                donor.setDonorName(res.getString("donorName"));
                donor.setBloodGroup(res.getString("bloodGroup"));
                donor.setLocation(res.getString("location"));
                donor.setAvailability(res.getString("availability"));
                donorsList.add(donor);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return donorsList;
    }

    @Override
    public List<SearchDonorDTO> allDonors() {
        List<SearchDonorDTO> donorsList = new ArrayList<>();
        try {
            String sql = "SELECT d.donorId, u.name AS donorName, d.bloodGroup, d.location, d.availability " +
                    "FROM BLOODDONORDETAILS d " +
                    "JOIN BLOODUSERS u ON d.donorId = u.userId";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            ResultSet res;
            res = preparedStatement.executeQuery();
            while (res.next()) {
                SearchDonorDTO donor = new SearchDonorDTO();
                donor.setDonorId(res.getInt("donorid"));
                donor.setDonorName(res.getString("donorName"));
                donor.setBloodGroup(res.getString("bloodgroup"));
                donor.setLocation(res.getString("location"));
                donor.setAvailability(res.getString("AVAILABILITY"));
                donorsList.add(donor);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return donorsList;
    }

    @Override
    public int getDonorCount() {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM BLOODDONORDETAILS";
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
    public int updateDonorAvailability(int donorId, String availability) {
        try {
            String sql = "UPDATE BLOODDONORDETAILS SET AVAILABILITY = ? WHERE DONORID = ?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, availability);
            preparedStatement.setInt(2, donorId);
            int res = 0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

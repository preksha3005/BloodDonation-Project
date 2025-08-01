package com.dao;

import com.dto.SearchDonorDTO;
import com.model.BloodDonorDetails;

import java.util.List;

public interface BloodDonorDao {
    int addDonorDetails(BloodDonorDetails donor);
    BloodDonorDetails getDonorById(int donorId);
    List<SearchDonorDTO> searchDonor(String bloodGroup, String location);
    List<SearchDonorDTO>allDonors();
    int getDonorCount();
    int updateDonorAvailability(int donorId, String availability);
}

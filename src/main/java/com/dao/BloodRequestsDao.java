package com.dao;

import com.dto.AllRequestDTO;
import com.dto.RequestFromRecipient;
import com.dto.RequestsOfRecipient;
import com.model.BloodRequests;

import java.util.List;

public interface BloodRequestsDao {
    int addRequest(BloodRequests request);
    List<RequestFromRecipient> getRequestByDonorId(int donorId);
    List<RequestsOfRecipient> getRequestByRecipientId(int recipientId);
    List<AllRequestDTO> getAllRequests();
    int getRequestCount();
    int updateRequestStatus(int requestId,String status);
}

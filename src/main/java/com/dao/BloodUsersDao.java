package com.dao;

import com.model.BloodUsers;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface BloodUsersDao {
    int registerUser(BloodUsers user);

    int loginUser(String email, String password);

    public BloodUsers getUserById(int userId);

    List<BloodUsers> getUserByRole(String role);

    String getRoleById(int id);

    int getRecipientCount();

    List<BloodUsers> getAllRecipients();
}

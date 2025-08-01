package com.dao;

import com.model.BloodUsers;
import com.util.DBUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BloodUsersDaoImpl implements BloodUsersDao {

    @Override
    public int registerUser(BloodUsers user) {
        try {
            String sql = "insert into BloodUsers(name,email,password,role) values(?,?,?,?)";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getRole());
            int res = 0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int loginUser(String email, String password) {
        try {
            String sql = "Select * from BloodUsers where email= ?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, email);
//            preparedStatement.setString(2,password);
            ResultSet res;
            int resId = 0;
            res = preparedStatement.executeQuery();
            if (res.next()) {
                resId = res.getInt("USERID");
                String actualPassword = res.getString("PASSWORD");
                if (actualPassword.equals(password)) {
                    return resId;
                } else {
                    return -1;
                }
            } else {
                return 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public BloodUsers getUserById(int userId) {
        try {
            String sql = "SELECT * FROM BLOODUSERS WHERE USERID=?";
            PreparedStatement ps = DBUtil.getConnection().prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                BloodUsers user = new BloodUsers();
                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                return user;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<BloodUsers> getUserByRole(String role) {
        List<BloodUsers> list = new ArrayList<>();
        try {
            String sql = "Select * from BLOODUSERS WHERE ROLE = ?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, role);
            ResultSet res;
            res = preparedStatement.executeQuery();
            while (res.next()) {
                BloodUsers user = new BloodUsers();
                user.setUserId(res.getInt("userid"));
                user.setName(res.getString("name"));
                user.setEmail(res.getString("email"));
                user.setPassword(res.getString("password"));
                user.setRole(res.getString("role"));
                list.add(user);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getRoleById(int id) {
        try {
            String sql = "SELECT ROLE FROM BLOODUSERS WHERE USERID=?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public int getRecipientCount() {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM BLOODUSERS WHERE ROLE='recipient'";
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
    public List<BloodUsers> getAllRecipients() {
        List<BloodUsers> recipientList = new ArrayList<>();
        try {
            String sql="SELECT * FROM BLOODUSERS WHERE ROLE='recipient'";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            ResultSet res;
            res=preparedStatement.executeQuery();
            while(res.next()){
                BloodUsers users = new BloodUsers();
                users.setUserId(res.getInt("USERID"));
                users.setName(res.getString("NAME"));
                users.setEmail(res.getString("email"));
                recipientList.add(users);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return recipientList;
    }
}

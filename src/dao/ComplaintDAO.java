package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ComplaintDAO {

    public void registerComplaint(int userId, int officerId, String complaintType,
                                  String description, Date complaintDate, String status) {

        String sql = "INSERT INTO complaints(user_id, officer_id, complaint_type, description, complaint_date, status) VALUES(?,?,?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, officerId);
            ps.setString(3, complaintType);
            ps.setString(4, description);
            ps.setDate(5, complaintDate);
            ps.setString(6, status);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Complaint registered successfully.");
            } else {
                System.out.println("Failed to register complaint.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewComplaints() {

        String sql = """
                SELECT c.complaint_id,
                       u.name,
                       o.officer_name,
                       c.complaint_type,
                       c.description,
                       c.complaint_date,
                       c.status
                FROM complaints c
                JOIN users u
                ON c.user_id = u.user_id
                JOIN officers o
                ON c.officer_id = o.officer_id
                """;

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----------- COMPLAINTS -----------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("complaint_id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("officer_name") + " | " +
                                rs.getString("complaint_type") + " | " +
                                rs.getString("description") + " | " +
                                rs.getDate("complaint_date") + " | " +
                                rs.getString("status")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void assignOfficer(int complaintId, int officerId) {

        String sql = "UPDATE complaints SET officer_id=? WHERE complaint_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, officerId);
            ps.setInt(2, complaintId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Officer assigned successfully.");
            } else {
                System.out.println("Complaint not found.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateComplaintStatus(int complaintId, String status) {

        String sql = "UPDATE complaints SET status=? WHERE complaint_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, complaintId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Complaint status updated successfully.");
            } else {
                System.out.println("Complaint not found.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteComplaint(int complaintId) {

        String sql = "DELETE FROM complaints WHERE complaint_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, complaintId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Complaint deleted successfully.");
            } else {
                System.out.println("Complaint not found.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
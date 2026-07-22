package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class OfficerDAO {

    public void addOfficer(String officerName, String department, String phone) {

        String sql = "INSERT INTO officers(officer_name, department, phone) VALUES (?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, officerName);
            ps.setString(2, department);
            ps.setString(3, phone);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Officer added successfully.");
            } else {
                System.out.println("Failed to add officer.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewOfficers() {

        String sql = "SELECT * FROM officers";

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----------- OFFICERS -----------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("officer_id") + " | " +
                                rs.getString("officer_name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getString("phone")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateOfficer(int officerId, String department, String phone) {

        String sql = "UPDATE officers SET department=?, phone=? WHERE officer_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, department);
            ps.setString(2, phone);
            ps.setInt(3, officerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Officer updated successfully.");
            } else {
                System.out.println("Officer not found.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteOfficer(int officerId) {

        String sql = "DELETE FROM officers WHERE officer_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, officerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Officer deleted successfully.");
            } else {
                System.out.println("Officer not found.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
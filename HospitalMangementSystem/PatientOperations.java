package HospitalMangementSystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PatientOperations {

    public static List<String> getDoctors() {
        List<String> doctors = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT dname FROM doctor")) {

            while (rs.next()) {
                doctors.add(rs.getString("dname"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctors;
    }
    
 public static void addPatient(String pname, int age, String contact, String doctor) {
    // Auto-generate a room number (e.g., 1-100)
    int room = 1 + (int)(Math.random() * 100);

    String sql = "INSERT INTO patient (pname, page, pcontact, proom, pdoctor) VALUES (?, ?, ?, ?, ?)";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, pname);
        pst.setInt(2, age);
        pst.setString(3, contact);
        pst.setInt(4, room);      // assign auto-generated room
        pst.setString(5, doctor);

        pst.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

 public static boolean addDoctor(String dname) {
    String sqlCheck = "SELECT * FROM doctor WHERE dname = ?";
    String sqlInsert = "INSERT INTO doctor (dname) VALUES (?)";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement pstCheck = con.prepareStatement(sqlCheck);
         PreparedStatement pstInsert = con.prepareStatement(sqlInsert)) {

        pstCheck.setString(1, dname);
        ResultSet rs = pstCheck.executeQuery();
        if (rs.next()) {
            return false; // doctor already exists
        }

        pstInsert.setString(1, dname);
        pstInsert.executeUpdate();
        return true; // inserted successfully
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}



public static void updatePatient(int id, String name, int age, String contact, String doctor) {

    String sql = "UPDATE patient SET pname=?, page=?, pcontact=?, pdoctor=? WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, contact);
        ps.setString(4, doctor);
        ps.setInt(5, id);

        int rows = ps.executeUpdate();   // execute only once
        System.out.println("Rows updated: " + rows);

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    
    public static ResultSet getDoctorsWithPatients() {
    String sql = "SELECT d.dname, GROUP_CONCAT(p.pname SEPARATOR ', ') AS patients " +
                 "FROM doctor d LEFT JOIN patient p ON d.dname = p.pdoctor " +
                 "GROUP BY d.dname";
    try {
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        return pst.executeQuery();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}


    public static void deletePatient(int id) {
        String sql = "DELETE FROM patient WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ResultSet viewPatients() {
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            return stmt.executeQuery("SELECT * FROM patient");
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

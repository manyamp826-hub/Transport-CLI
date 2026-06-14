// =======================
// FILE : PassModule.java
// =======================

import java.sql.*;
import java.util.Scanner;

public class PassModule {

    Scanner sc = new Scanner(System.in);

    public void issuePass() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Route ID : ");
            int routeId = sc.nextInt();

            String query =
                    "insert into passes(student_id,route_id,issue_date,expiry_date,status) " +
                    "values(?,?,CURDATE(),DATE_ADD(CURDATE(), INTERVAL 30 DAY),'ACTIVE')";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, studentId);
            pst.setInt(2, routeId);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("Pass Issued Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void renewPass() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Pass ID : ");
            int passId = sc.nextInt();

            String query =
                    "update passes set expiry_date = DATE_ADD(expiry_date, INTERVAL 30 DAY), status='ACTIVE' where pass_id=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, passId);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("Pass Renewed Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewExpiredPasses() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from passes where expiry_date < CURDATE()";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== EXPIRED PASSES =====");

            while (rs.next()) {

                System.out.println(
                        "Pass ID : " + rs.getInt("pass_id") +
                        " | Student ID : " + rs.getInt("student_id") +
                        " | Expiry : " + rs.getDate("expiry_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewMyPass(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from passes where student_id=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, studentId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("\n===== MY PASS =====");

                System.out.println("Pass ID : " + rs.getInt("pass_id"));
                System.out.println("Route ID : " + rs.getInt("route_id"));
                System.out.println("Issue Date : " + rs.getDate("issue_date"));
                System.out.println("Expiry Date : " + rs.getDate("expiry_date"));
                System.out.println("Status : " + rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void checkExpiryStatus(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select expiry_date,status from passes where student_id=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, studentId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println("Expiry Date : " + rs.getDate("expiry_date"));
                System.out.println("Status : " + rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
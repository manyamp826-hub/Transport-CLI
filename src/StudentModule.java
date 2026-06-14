// =======================
// FILE : StudentModule.java
// =======================

import java.sql.*;
import java.util.Scanner;

public class StudentModule {

    Scanner sc = new Scanner(System.in);

    public void registerStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Department : ");
            String dept = sc.nextLine();

            System.out.print("Enter Password : ");
            String password = sc.nextLine();

            String query = "insert into students(name,department,password) values(?,?,?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, dept);
            pst.setString(3, password);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Registered Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   public int loginStudent() {

    int studentId = -1;

    try {

        Connection con = DBConnection.getConnection();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID : ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        String query =
        "SELECT * FROM students WHERE student_id=? AND password=?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, id);
        pst.setString(2, password);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            System.out.println("Login Successful");

            studentId = id;

        } else {

            System.out.println("Invalid Login");
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return studentId;
}
}
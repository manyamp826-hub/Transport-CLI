// =======================
// FILE : RouteModule.java
// =======================

import java.sql.*;
import java.util.Scanner;

public class RouteModule {

    Scanner sc = new Scanner(System.in);

    public void addRoute() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Source : ");
            String source = sc.nextLine();

            System.out.print("Enter Destination : ");
            String destination = sc.nextLine();

            System.out.print("Enter Distance : ");
            double distance = sc.nextDouble();

            System.out.print("Enter Fare : ");
            double fare = sc.nextDouble();

            String query = "insert into routes(source,destination,distance,fare) values(?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, source);
            pst.setString(2, destination);
            pst.setDouble(3, distance);
            pst.setDouble(4, fare);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("Route Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewRoutes() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from routes";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== ROUTES =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("route_id") + " | " +
                        rs.getString("source") + " -> " +
                        rs.getString("destination") + " | Distance : " +
                        rs.getDouble("distance") + " KM | Fare : " +
                        rs.getDouble("fare")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
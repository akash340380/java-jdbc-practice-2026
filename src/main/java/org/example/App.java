package org.example;

import javax.xml.transform.Result;
import java.sql.*;
import java.util.Scanner;

import static java.lang.Class.forName;

public class App {
    public static void main(String[] args) throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/jdbc_practice_2026";
            String user = "root";
            String password = "root";

            Connection connection = DriverManager.getConnection(url, user, password);

            System.out.println("Connection established successfully.");

            String sql = "SELECT * FROM student";

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");

                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
            }

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO student (name, email) VALUES (?, ?)");


            Scanner scan = new Scanner(System.in);
            System.out.print("Enter name: ");
            String userName = scan.nextLine();
            System.out.print("Enter email: ");
            String userEmail = scan.nextLine();
            preparedStatement.setString(1, userName);
            preparedStatement.setString(2, userEmail);

            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");

            System.out.println("Updated student records:");

            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");

                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
            }


        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }
    }
}

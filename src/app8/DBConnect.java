/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app8;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Jeffrey
 */
public class DBConnect {
    public boolean AddData(String id, String name, String type, int price)
    {
        String url = "jdbc:mysql://localhost:3306/furniture";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            String sql = "INSERT INTO furniture (id, name, type, price) VALUES (?, ?, ?, ?)";
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, type);
            preparedStatement.setInt(4, price);
            preparedStatement.execute();
            
            connection.close();
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ArrayList<Furniture> ReadAllData()
    {
        ArrayList<Furniture> furnitureList = new ArrayList<>();
        
        String url = "jdbc:mysql://localhost:3306/furniture";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            Statement statement = connection.createStatement();
            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM furniture");
            
            while (resultSet.next()) {
//                System.out.println(resultSet.getString(3) + resultSet.getString(4) + resultSet.getString(5) + resultSet.getString(6));
                String id = resultSet.getString(1);
                String name = resultSet.getString(2);
                String type = resultSet.getString(3);
                int price = resultSet.getInt(4);
                
                Furniture furniture = new Furniture(id, name, type, price);
                
                furnitureList.add(furniture);
            }
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return furnitureList;
    }
    
    public int getLatestID()
    {
        int latestID = 0;
        
        String url = "jdbc:mysql://localhost:3306/furniture";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            Statement statement = connection.createStatement();
            
            ResultSet resultSet = statement.executeQuery("SELECT CAST(SUBSTRING(id, 3) AS UNSIGNED) AS max_id FROM furniture ORDER BY max_id DESC LIMIT 1;");
            
            if (resultSet.next()) {
                latestID = resultSet.getInt("max_id");
            }
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return latestID;
    }
    
    public boolean updateData(String id, String name, String type, int price)
    {
        String url = "jdbc:mysql://localhost:3306/furniture";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            String sql = "UPDATE furniture SET name = ?, type = ?, price = ? WHERE id = ?";
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, type);
            preparedStatement.setInt(3, price);
            preparedStatement.setString(4, id);
            preparedStatement.execute();
            
            connection.close();
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteData(String id)
    {
        String url = "jdbc:mysql://localhost:3306/furniture";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            String sql = "DELETE FROM furniture WHERE id = ?";
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            
            preparedStatement.setString(1, id);
            preparedStatement.execute();
            
            connection.close();
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

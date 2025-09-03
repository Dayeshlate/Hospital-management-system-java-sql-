package hospitalmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class patient {
    private Connection connection;
    private Scanner scanner;

    public patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addpatient() {
        System.out.print("Enter patient ");
        String name = scanner.next();
        System.out.print("Enter patient age ");
        int age = scanner.nextInt();
        System.out.print("enter patient gender ");
        String gender = scanner.next();

        try {
            String query = "INSERT INTO PATIANTS(name,age,gender) VALUES(?,?,?) ";
            PreparedStatement prepareStatement = connection.prepareStatement(query);
            prepareStatement.setString(1, name);
            prepareStatement.setInt(2, age);
            prepareStatement.setString(3, gender);
            int affectedRow = prepareStatement.executeUpdate();
            if (affectedRow > 0) {
                System.out.println("Patient Added Succesfully!");
            } else {
                System.out.println("Failed to add patient");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewPatient() {
        String query = "SELECT * FROM PATIANTS";
    try

    {
        PreparedStatement prepareStatement = connection.prepareStatement(query);
        ResultSet resultSet = prepareStatement.executeQuery();
        System.out.println("+------------+---------------------+---------+------------+");
        System.out.println("| Patient id | Name                | Age     | Gender     |");
        System.out.println("+------------+---------------------+---------+------------+");
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            int age = resultSet.getInt("age");
            String gender = resultSet.getString("gender");
            System.out.printf("|%-12s|%-21s|%-9s|%-12S|\n" ,id,name,age,gender);
            System.out.println("+------------+---------------------+---------+------------+");
        }
    }catch(SQLException e){
        e.printStackTrace();
    }
}
    public boolean getpatiantById(int id){
        String queary = "SELECT * FROM PATIANTS where id = ?";
        try{
            PreparedStatement prepareStatement = connection.prepareStatement(queary);
            prepareStatement.setInt(1,id);
            ResultSet resultSet = prepareStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}


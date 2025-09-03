package hospitalmanagementsystem;

import java.sql.*;
import java.util.Scanner;

public class Hospitalmanagementsystem {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/hospitalmanagement";
    private static final String username = "root";
    private static final String password = "root";
    private static Scanner scanner = new Scanner(System.in);



    public static void main(String[] args){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            patient patient = new patient(connection,scanner);
            Doctor doctor = new Doctor(connection);
            while (true){
                System.out.println("Hospital managemennt system");
                System.out.println("1. Add patient");
                System.out.println("2. view patient");
                System.out.println("3. view Doctor");
                System.out.println("4. Book appoinment");
                System.out.println("5. exit");
                System.out.println("Enter your chioce");
                int choice = scanner.nextInt();

                switch(choice){
                    case 1:
                            //Add patient
                            patient.addpatient();
                            break;

                    case 2:
                            // view patient
                             patient.viewPatient();
                             break;
                    case 3:
                        //view Doctor
                        doctor.viewDoctor();
                        break;
                    case 4:
                        bookAppointment(patient,doctor,connection,scanner);
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Enter valid choice");

                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public static void bookAppointment(patient p,Doctor doctor,Connection connection, Scanner scanner){
        System.out.println("Enter Patient Id: ");
        int patiantId = scanner.nextInt();
        System.out.println("Enter doctor id:  ");
        int doctorId = scanner.nextInt();
        System.out.println("Enter appointment date date(YYYY-MM-DD)");
        String appointmentDate = scanner.next();
        if(p.getpatiantById(patiantId) && doctor.getpDoctorById(doctorId)){
            if(checkDoctorAvailabiliity(doctorId,appointmentDate,connection)) {
                String appointmentQuery = "INSERT INTO appointement(P_ID, D_ID, ADATE) VALUES(?,?,?)";
                try {
                    PreparedStatement prepareStatement = connection.prepareStatement(appointmentQuery);
                    prepareStatement.setInt(1, patiantId);
                    prepareStatement.setInt(2, doctorId);
                    prepareStatement.setString(3, appointmentDate);
                    int rowsAffected = prepareStatement.executeUpdate();
                    if (rowsAffected > 0) {
                        System.out.println("appointment boooked");
                    } else {
                        System.out.println("Failded to book appointment");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }else{
        System.out.println("either patient or doctor does not exist");
     }
    }
    public static boolean checkDoctorAvailabiliity(int doctorid, String appointDate,Connection connection){
        String query = "SELECT COUNT(*) FROM appointement WHERE D_ID =? AND adate =?";
        try{
            PreparedStatement prepareStatement = connection.prepareStatement(query);
            prepareStatement.setInt(1,doctorid);
            prepareStatement.setString(2,appointDate);
            ResultSet resultSet = prepareStatement.executeQuery();
            if(resultSet.next()){
                int count = resultSet.getInt(1);
                if(count == 0){
                    return true;
                }else{
                    return false;
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}

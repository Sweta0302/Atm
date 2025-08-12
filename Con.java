package Bank.management.system;

import java.sql.*;

public class Con {

    Connection connection;
    Statement statement;


    public Con(){
        

        try {
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem","root","Gouri@2005");
            statement= connection.createStatement();

        }
        catch (Exception e)
        {
            //noinspection CallToPrintStackTrace
            e.printStackTrace();
        }
    }
}

package com.crisvel.empresa.Db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    public static final String url = "jdbc:mysql://localhost:3306/administracion_basedatos";
    public static final String user = "root"; 
    public static final String password = ""; 

    public static Connection getconnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);

    }


    
}

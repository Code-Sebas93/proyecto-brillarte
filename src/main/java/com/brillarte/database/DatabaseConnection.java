package com.brillarte.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class DatabaseConnection {
    private static final String PROPERTIES_FILE = "/database.properties";
    private static Connection connection = null;
    
    // Configuración de conexión
    private static String URL;
    private static String USERNAME;
    private static String PASSWORD;
    private static String DRIVER;
    
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        Properties props = new Properties();
        try (InputStream input = DatabaseConnection.class.getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                System.out.println("No se pudo encontrar " + PROPERTIES_FILE);
                // Configuración por defecto si no encuentra el archivo
                URL = "jdbc:mysql://127.0.0.1:3306/pbrillarte?useSSL=false&serverTimezone=UTC";
                USERNAME = "root";
                PASSWORD = "root";
                DRIVER = "com.mysql.cj.jdbc.Driver";
                return;
            }
            props.load(input);
            
            URL = props.getProperty("db.url");
            USERNAME = props.getProperty("db.username");
            PASSWORD = props.getProperty("db.password");
            DRIVER = props.getProperty("db.driver");
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Cargar el driver
                Class.forName(DRIVER);
                
                // Crear la conexión
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Conexión exitosa a la base de datos!");
                
            } catch (ClassNotFoundException e) {
                System.out.println("Error: No se encontró el driver de MySQL");
                e.printStackTrace();
            } catch (SQLException e) {
                System.out.println("Error de conexión a la base de datos");
                e.printStackTrace();
            }
        }
        return connection;
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Conexión cerrada correctamente");
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión");
                e.printStackTrace();
            }
        }
    }
}
package com.brillarte.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("Iniciando prueba de conexión...");
        testDatabaseConnection();
    }
    
    public static void testDatabaseConnection() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            // Obtener conexión
            conn = DatabaseConnection.getConnection();
            
            if (conn != null) {
                System.out.println("¡Conexión exitosa!");
                
                // Crear una consulta de prueba
                stmt = conn.createStatement();
                rs = stmt.executeQuery("SELECT 1 as test_column");
                
                if (rs.next()) {
                    System.out.println("Consulta exitosa. Resultado: " + rs.getInt("test_column"));
                }
                
                // Mostrar información de la base de datos
                System.out.println("URL: " + conn.getMetaData().getURL());
                System.out.println("Usuario: " + conn.getMetaData().getUserName());
                System.out.println("Driver: " + conn.getMetaData().getDriverName());
                
            } else {
                System.out.println("No se pudo establecer la conexión");
            }
            
        } catch (SQLException e) {
            System.out.println("Error en la prueba de conexión:");
            e.printStackTrace();
        } finally {
            // Cerrar recursos
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DatabaseConnection.closeConnection();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
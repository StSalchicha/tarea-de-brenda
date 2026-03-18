/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registradora;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author banan
 */
public class ConexionDB {
    private final String URL_BASE = "jdbc:postgresql://localhost:5432/";
    private final String USUARIO = "postgres";
    private final String PASSWORD = "madoka";                               // cambia la contraseña por la que tengas tu Chris xd
    
    public Connection conectar(String nombreBaseDatos){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL_BASE + nombreBaseDatos, USUARIO, PASSWORD);
            System.out.println("Conectado exitosamente a: " + nombreBaseDatos);
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + nombreBaseDatos);
            e.printStackTrace();
        }
    return conexion;
    }
    
    public void desconectar(Connection conexion) {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexion cerrada.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

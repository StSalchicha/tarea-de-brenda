/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registradora;

import java.sql.Connection;

/**
 *
 * @author banan
 */
public class Registradora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ConexionDB gestorConexiones = new ConexionDB();
        System.out.println("Iniciando prueba de conexiones...\n");
        
        Connection conexionSucursalA = gestorConexiones.conectar("almacen_a");
        
        Connection conexionSucursalB = gestorConexiones.conectar("almacen_b");
        
        System.out.println("\n--- Resumen del estado ---");
        if (conexionSucursalA != null && conexionSucursalB != null) {
            System.out.println("Ambas bases de datos estan conectadas y esperando instrucciones.");
        } else {
            System.out.println("Hubo un problema. Revisa tus credenciales, el nombre de las BD, o si olvidaste agregar el .jar de JDBC.");
        }
        
        System.out.println("--------------------------\n");
        gestorConexiones.desconectar(conexionSucursalA);
        gestorConexiones.desconectar(conexionSucursalB);
    }
    
}

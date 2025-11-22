package Policomida;



import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.SQLException;



public class Conexion {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=PoliComida;user=PoliUser;password=MiClaveSegura123;encrypt=true;trustServerCertificate=true;";

    private static Connection conexion = null;



    public static Connection getConexion() {

        try {

            if (conexion == null || conexion.isClosed()) {

                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

                conexion = DriverManager.getConnection(URL);

                System.out.println("✅ Conectado a la base de datos PoliComida con usuario y contraseña");

            }

        } catch (ClassNotFoundException e) {

            System.out.println("❌ No se encontró el driver JDBC: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("❌ Error al conectar: " + e.getMessage());

        }

        return conexion;

    }



    public static void cerrarConexion() {

        try {

            if (conexion != null && !conexion.isClosed()) {

                conexion.close();

                System.out.println("🔒 Conexión cerrada.");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}
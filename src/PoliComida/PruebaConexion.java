package Policomida;



import java.sql.Connection;



public class PruebaConexion {

    public static void main(String[] args) {

        Connection con = Conexion.getConexion();



        if (con != null) {

            System.out.println("🎉 Conexión exitosa con SQL Server.");

            Conexion.cerrarConexion();

        } else {

            System.out.println("❌ No se pudo conectar.");

        }

    }

}

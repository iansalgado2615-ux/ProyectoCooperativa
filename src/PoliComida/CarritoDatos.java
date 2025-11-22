package Policomida;



import java.util.ArrayList;

import java.util.List;



public class CarritoDatos {

    private static List<Producto> productos = new ArrayList<>();



    public static void agregarProducto(Producto p) {

        productos.add(p);

    }



    public static List<Producto> obtenerProductos() {

        return productos;

    }



    public static void limpiar() {

        productos.clear();

    }



    public static double getTotal() {

        return productos.stream().mapToDouble(Producto::getPrecio).sum();

    }

}

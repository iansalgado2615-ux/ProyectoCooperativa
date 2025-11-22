package Policomida;



import java.util.List;



public class Producto {

    private String nombre;

    private double precio;

    private List<String> ingredientes;  // puede ser null o vacío si no hay personalización



    public Producto(String nombre, double precio) {

        this.nombre = nombre;

        this.precio = precio;

    }



    public Producto(String nombre, double precio, List<String> ingredientes) {

        this.nombre = nombre;

        this.precio = precio;

        this.ingredientes = ingredientes;

    }



    public String getNombre() {

        return nombre;

    }



    public double getPrecio() {

        return precio;

    }



    public List<String> getIngredientes() {

        return ingredientes;

    }



    @Override

    public String toString() {

        if (ingredientes == null || ingredientes.isEmpty()) {

            return nombre + " - $" + precio;

        } else {

            return nombre + " - $" + precio + " (Ingredientes: " + String.join(", ", ingredientes) + ")";

        }

    }

}
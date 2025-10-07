public class Producto {
    private String nombre, categoria;
    private double precio;
    private static final String[] categoriasValidas = {"Bebidas", "Bakery", "General"};

    Producto(){
        this.nombre = "Generico";
        this.precio = 1;
        this.categoria = "General";

    }

    Producto(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = "General";
    }

    Producto(String nombre, double precio, String categoria){
        this.nombre = nombre;
        this.precio = precio;
        boolean esValida = false;
        for (String c : categoriasValidas) {
            if (c.equalsIgnoreCase(categoria)) {
                esValida = true;
                break;
            }
        }

        if (esValida) {
            this.categoria = categoria;
        } else {
            this.categoria = "General";
        }
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }

    public void mostrarImpresion(){
        System.out.println("Producto: " + this.nombre + ", Categoria: " + this.categoria + ", Precio: " + this.precio);
    }

}

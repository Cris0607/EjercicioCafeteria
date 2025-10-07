import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private Cliente cliente;
    private List<Producto> items;

    Pedido(Cliente cliente){
        this.cliente = cliente;
        this.items = new ArrayList<>();
    }


    public void agregar(Producto producto){
        if (producto != null) {
            items.add(producto);
        }
    }


    public void agregar(String nombre, double precio){
        items.add(new Producto(nombre, precio));
    }


    public void agregar(String nombre, double precio, String categoria){
        items.add(new Producto(nombre, precio, categoria));
    }

    //Total sin descuento
    public double total(){
        return redondear2(calcularSubtotal());
    }

    //Total con descuento en porcentaje (ejemplo 10 => 10%)
    public double total(double descuentoPorcentaje){
        double subtotal = calcularSubtotal();
        double conDesc = aplicarDescuento(subtotal, descuentoPorcentaje);
        return redondear2(conDesc);
    }

    public Cliente getCliente(){ return cliente; }
    public List<Producto> getItems(){ return new ArrayList<>(items); } //copia defensiva

    //Metodos privados
    private double calcularSubtotal(){
        double s = 0.0;
        for(Producto p : items){
            s += p.getPrecio();
        }
        return s;
    }

    private double aplicarDescuento(double subtotal, double porcentaje){
        if (porcentaje <= 0) return subtotal;
        if (porcentaje >= 100) return 0.0;
        double factor = 1 - (porcentaje / 100.0);
        return subtotal * factor;
    }

    private double redondear2(double valor){
        return Math.round(valor * 100.0) / 100.0;
    }


    public void mostrarDetalle(){
        System.out.println("=== Pedido de: " + cliente.getNombre() + " ===");
        if (items.isEmpty()){
            System.out.println("(Sin productos)");
        } else {
            for(Producto p : items){
                p.mostrarImpresion();
            }
        }
        System.out.println("Subtotal: $" + String.format("%.2f", total()));
    }
}

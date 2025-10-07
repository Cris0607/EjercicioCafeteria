import java.util.Random;
public class Cliente {
    private String nombre;
    private int id, edad;

    Cliente(){
        this.nombre = "Consumidor Final";
        this.id = generarIdAleatorio();
    }

    Cliente(String nombre, int edad){
        this.nombre = nombre;
        this. id = generarIdAleatorio();
        this.edad = edad;
    }

    Cliente(String nombre, int id, int edad){
        this.nombre = nombre;
        this.id = id;
        this.edad = edad;
    }

    public Pedido crearPedido() {
        return new Pedido(this);
    }


    public String getNombre() { return nombre; }
    public int getId() { return id; }
    public int getEdad() { return edad; }


    private int generarIdAleatorio() {
        Random random = new Random();
        return random.nextInt(900000) + 100000; // genera número entre 100000 y 999999
    }

    public void mostrarDatos(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Id: " + this.id);
        System.out.println("Edad: " + this.edad);
    }
}

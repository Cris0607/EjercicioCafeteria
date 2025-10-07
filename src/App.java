public class App {
    public static void main(String[] args) {

        //Clientes

        //Consumidor Final, id aleatorio
        Cliente c1 = new Cliente();
        //Nombre + edad, id aleatorio
        Cliente c2 = new Cliente("Joselyn", 21);
        //Con id ingresado
        Cliente c3 = new Cliente("Alex", 123456, 30);

        //Productos
        Producto pr1 = new Producto();
        Producto pr2 = new Producto("Capuchino", 2.50);
        Producto pr3 = new Producto("Latte", 3.00, "Bebidas");
        Producto pr4 = new Producto("Croissant", 1.80, "Bakery");
        //Inválido -> quedará "General"
        Producto pr5 = new Producto("Tè Chai", 2.20, "bebidaz");

        //Cliente crea su pedido
        Pedido pedido = c2.crearPedido();

        //Agregar Productos
        pedido.agregar(pr1);
        pedido.agregar("Espresso", 1.50, "Bebidas");
        pedido.agregar("Galleta", 0.90);
        pedido.agregar(pr3);
        pedido.agregar(pr4);
        pedido.agregar(pr2);
        //Categoría inválida -> Producto lo ajusta a "General"
        pedido.agregar(pr5);

        //Mostrar detalles y totales
        System.out.println("Cliente:");
        c2.mostrarDatos();

        pedido.mostrarDetalle();
        double totalSinDesc = pedido.total();
        double totalCon10 = pedido.total(10); //10% descuento

        System.out.println("Total sin descuento: $" + totalSinDesc);
        System.out.println("Total con 10% de descuento: $" + totalCon10);

    }
}

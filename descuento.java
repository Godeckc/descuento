import java.util.Scanner;
public class descuento{

    public static void main (String []args) {
        Scanner cliente = new Scanner (System.in);
        double producto1, producto2, producto3, producto4, producto5, total;
        double DESCUENTO = .10;

        System.out.println("Ingresa tus 5 productos");
        
        System.out.println("Ingresa tu primer producto");
        producto1 = cliente.nextDouble();

        System.out.println("Ingresa tu segundo producto");
        producto2 = cliente.nextDouble();

        System.out.println("Ingresa tu tercer producto");
        producto3 = cliente.nextDouble();

        System.out.println("Ingresa tu cuarto producto");
        producto4 = cliente.nextDouble();

        System.out.println("Ingresa tu quinto producto");
        producto5 = cliente.nextDouble();

        total = (producto1+producto2+producto3+producto4+producto5)*DESCUENTO;

        System.out.println("El descuento aplicado sera " +total);
    }
}

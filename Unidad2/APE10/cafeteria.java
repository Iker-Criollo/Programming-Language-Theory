import java.util.Scanner;

public class cafeteria {

    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        String continuar = "s";
        
        do {
            
            int num_clientes = 0;
            String nombre = "";
            int cantidad_prod = 0;
            float precio_prod = 0.0f;
            float total_dia = 0.0f;
            int cant_total = 0;
            int op = 0;
            
            System.out.println("\nIngrese la cantidad de clientes");
            num_clientes = sc.nextInt();
            
            for (int i = 0; i < num_clientes; i++) {
                sc.nextLine();
                System.out.println("\nRegistro cliente "+(i+1));
                System.out.println("Ingrese el nombre del cliente");
                nombre = sc.nextLine();

                System.out.println("\nQue producto desea comprar");
                System.out.println("1) Cafe");
                System.out.println("2) Sandwich");
                System.out.println("3) Jugo natural");
                op = sc.nextInt();

                while (op < 1 || op > 3) {
                    System.out.println("Error: Introduzca un producto dentro de la lista de 1 a 3");
                    op = sc.nextInt();
                }

                System.out.println("\nCuantas unidades del producto va a comprar?");
                cantidad_prod = sc.nextInt();
                cant_total += cantidad_prod;

                switch (op) {
                    case 1: precio_prod = 1.5f*cantidad_prod;
                        
                        break;
                
                    case 2: precio_prod = 2.5f*cantidad_prod;
                        
                        break;
                
                    case 3: precio_prod = 2.0f*cantidad_prod;
                        
                        break;
                
                    default:
                        break;
                }
                total_dia += precio_prod;
                System.out.println("\nEl cliente "+nombre+" tiene que pagar un total de: "+precio_prod+"$");
            }
            System.out.println("\nInforme del dia");
            System.out.println("Cantidad de productos vendidos "+cant_total);
            System.out.println("Ganancia total del dia: "+total_dia+"$\n");

            System.out.println("Presione s para registrar mas clientes");
            continuar = sc.next();

        } while (continuar.equals("s"));

        sc.close();

    }
    
}
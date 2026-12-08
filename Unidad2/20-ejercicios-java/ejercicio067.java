import java.util.Scanner;

public class ejercicio067 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_lectores = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 31;
        	float promedio_lector = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de lectores a procesar");
            num_lectores = sc.nextInt();
            
            while (num_lectores < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_lectores = sc.nextInt();
            }

            for (int i = 0; i < num_lectores; i++) {
                
                int total_lector = 0;

                System.out.println("\nLector "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese el total de libros prestados para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 0 || registro[j] > 30) {
                        System.out.println("Error: el total de libros prestados deben estar entre 0 y 30");
                        intentos_inval ++;
                        System.out.println("Ingrese la cantidad de libros");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 15) {
                        if (registro[j] <= 5) {
                            clasificacion = "Baja";
                        }
                        else{
                            clasificacion = "Media";
                        }
                    }
                    else{
                        clasificacion = "Alta";
                    }

                    System.out.println("Clasificacion del registro: Cantidad "+clasificacion+"\n");

                    if (registro[j] > mayor) {
                        mayor = registro[j];
                    }
                    if (registro[j] < menor) {
                        menor = registro[j];
                    }

                    registros_val ++;
                    suma +=registro[j];
                    total_lector +=registro[j];
                }

               

                promedio_lector = (float) total_lector / TAM_GRUP;

                if (promedio_lector <= 15 ) {
                    if (promedio_lector <=5) {
                        clasificacion = "Baja";
                    }
                    else{
                        clasificacion = "Media";
                    }
                }
                else{
                    clasificacion = "Alta";
                }

                switch (clasificacion) {
                    case "Baja":{
                        situacion = "Uso ocasional";
                        break;
                    }
                    case "Media":{
                        situacion = "Uso regular";
                        break;
                    }
                    case "Alta":{
                        situacion  = "Uso intensivo";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del lector "+(i+1));
                System.out.println("Total de libros prestados: "+total_lector);
                System.out.println("Libros prestados promedio "+promedio_lector);
                System.out.println("Situacion "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 15) {
                if (promedio_general <= 5) {
                    clasificacion_final = "Baja";
                }
                else{
                    clasificacion_final = "Media";
                }
            }
            else{
                clasificacion_final = "Alta";
            }

            System.out.println("\nInforme General");
            System.out.println("Total de intentos de ingreso: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General "+promedio_general);
            System.out.println("Clasificacion General "+clasificacion_final);
            System.out.println("Valor Mayor: "+mayor);
            System.out.println("Valor Menor: "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas Lectores");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}

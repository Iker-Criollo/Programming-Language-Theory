import java.util.Scanner;

public class ejercicio071 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_huespedes = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 31;
        	float promedio_huesp = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de huéspedes a procesar");
            num_huespedes = sc.nextInt();
            
            while (num_huespedes < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_huespedes = sc.nextInt();
            }

            for (int i = 0; i < num_huespedes; i++) {
                
                int total_huesp = 0;

                System.out.println("\nHuésped: "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese la cantidad de noches reservadas para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 1 || registro[j] > 30) {
                        System.out.println("Error: la cantidad de noches debe estar entre 1 y 30");
                        intentos_inval ++;
                        System.out.println("Ingrese las noches reservadas");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 10) {
                        if (registro[j] <= 3) {
                            clasificacion = "Corta";
                        }
                        else{
                            clasificacion = "Media";
                        }
                    }
                    else{
                        clasificacion = "Larga";
                    }

                    System.out.println("Clasificacion del registro: "+clasificacion+"\n");

                    if (registro[j] > mayor) {
                        mayor = registro[j];
                    }
                    if (registro[j] < menor) {
                        menor = registro[j];
                    }

                    registros_val ++;
                    suma +=registro[j];
                    total_huesp +=registro[j];
                }

               

                promedio_huesp = (float) total_huesp / TAM_GRUP;

                if (promedio_huesp <= 10 ) {
                    if (promedio_huesp <=3) {
                        clasificacion = "Corta";
                    }
                    else{
                        clasificacion = "Media";
                    }
                }
                else{
                    clasificacion = "Larga";
                }

                switch (clasificacion) {
                    case "Corta":{
                        situacion = "Estancia breve";
                        break;
                    }
                    case "Media":{
                        situacion = "Estancia estándar";
                        break;
                    }
                    case "Larga":{
                        situacion  = "Estancia prolongada";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del huésped "+(i+1));
                System.out.println("Noches reservadas totales: "+total_huesp);
                System.out.println("Promedio de noches reservadas: "+promedio_huesp);
                System.out.println("Situacion: "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 10) {
                if (promedio_general <= 3) {
                    clasificacion_final = "Corta";
                }
                else{
                    clasificacion_final = "Media";
                }
            }
            else{
                clasificacion_final = "Larga";
            }

            System.out.println("\nInforme General");
            System.out.println("Intentos Procesados: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General: "+promedio_general);
            System.out.println("Clasificacion de la estancia: "+clasificacion_final);
            System.out.println("Valor Mayor: "+mayor);
            System.out.println("Valor Menor: "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas huéspedes");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}

import java.util.Scanner;


public class ejercicio068 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_medidores = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 1501;
        	float promedio_med = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de medidores a procesar");
            num_medidores = sc.nextInt();
            
            while (num_medidores < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_medidores = sc.nextInt();
            }

            for (int i = 0; i < num_medidores; i++) {
                
                int total_med = 0;

                System.out.println("\nMedidor "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese el consumo eléctrico en (kWh) para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 1 || registro[j] > 1500) {
                        System.out.println("Error: el valor debe estar entre 1 y 1500 (kWh)");
                        intentos_inval ++;
                        System.out.println("Ingrese el consumo eléctrico en (kWh)");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 600) {
                        if (registro[j] <= 200) {
                            clasificacion = "Bajo";
                        }
                        else{
                            clasificacion = "Medio";
                        }
                    }
                    else{
                        clasificacion = "Alto";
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
                    total_med +=registro[j];
                }

               

                promedio_med = (float) total_med / TAM_GRUP;

                if (promedio_med <= 600 ) {
                    if (promedio_med <=200) {
                        clasificacion = "Bajo";
                    }
                    else{
                        clasificacion = "Medio";
                    }
                }
                else{
                    clasificacion = "Alto";
                }

                switch (clasificacion) {
                    case "Bajo":{
                        situacion = "Consumo bajo";
                        break;
                    }
                    case "Medio":{
                        situacion = "Consumo moderado";
                        break;
                    }
                    case "Alto":{
                        situacion  = "Consumo elevado";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del medidor "+(i+1));
                System.out.println("Consumo eléctrico total en (kWh): "+total_med);
                System.out.println("Consumo eléctrico promedio: "+promedio_med);
                System.out.println("Situacion "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 600) {
                if (promedio_general <= 200) {
                    clasificacion_final = "Bajo";
                }
                else{
                    clasificacion_final = "Medio";
                }
            }
            else{
                clasificacion_final = "Alto";
            }

            System.out.println("\nInforme General");
            System.out.println("Total de intentos de ingreso: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General en (kWh): "+promedio_general);
            System.out.println("Clasificación final: "+clasificacion_final);
            System.out.println("Valor mayor (kWh): "+mayor);
            System.out.println("Valor menor (kWh): "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas medidores");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}

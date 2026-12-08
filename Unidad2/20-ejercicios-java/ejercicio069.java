import java.util.Scanner;

public class ejercicio069 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_pacientes = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 101;
        	float promedio_pac = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de pacientes a procesar");
            num_pacientes = sc.nextInt();
            
            while (num_pacientes < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_pacientes = sc.nextInt();
            }

            for (int i = 0; i < num_pacientes; i++) {
                
                int total_pac = 0;

                System.out.println("\nPaciente "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese el nivel de prioridad (puntos) para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 1 || registro[j] > 100) {
                        System.out.println("Error: el valor debe estar entre 1 y 100 puntos");
                        intentos_inval ++;
                        System.out.println("Ingrese el nivel de prioridad (puntos)");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 70) {
                        if (registro[j] <= 30) {
                            clasificacion = "Baja";
                        }
                        else{
                            clasificacion = "Media";
                        }
                    }
                    else{
                        clasificacion = "Alta";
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
                    total_pac +=registro[j];
                }

               

                promedio_pac = (float) total_pac / TAM_GRUP;

                if (promedio_pac <= 70 ) {
                    if (promedio_pac <=30) {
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
                        situacion = "Atención diferida";
                        break;
                    }
                    case "Media":{
                        situacion = "Atención programada";
                        break;
                    }
                    case "Alta":{
                        situacion  = "Atención urgente";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del paciente "+(i+1));
                System.out.println("Nivel de prioridad total (puntos): "+total_pac);
                System.out.println("Nivel de prioridad promedio: "+promedio_pac);
                System.out.println("Situacion "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 70) {
                if (promedio_general <= 30) {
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
            System.out.println("Intentos Totales: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General en (puntos): "+promedio_general);
            System.out.println("Clasificacion General "+clasificacion_final);
            System.out.println("Valor mayor en (puntos): "+mayor);
            System.out.println("Valor menor en (puntos): "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas pacientes");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}

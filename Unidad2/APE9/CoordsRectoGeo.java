import java.util.Scanner;


public class CoordsRectoGeo {

    public double calcularMODULO(double a, double b){
        double modulo = Math.sqrt(Math.pow(a, 2.0) + Math.pow(b, 2.0));
        return  modulo;
    }

    public  String calcularRUMBO(double a,double b){
        String rumbo = "";
        double angulo = Math.toDegrees(Math.atan(Math.abs(a) / Math.abs(b)));
        String angulo2 = String.format(java.util.Locale.US,"%.2f", angulo);
        if (a > 0 && b > 0) {
            rumbo = ("N"+angulo2+"°"+"E");
        }
        else if (a < 0 && b > 0) {
            rumbo = ("N" + angulo2+"°" + "O");
        }
        else if (a < 0 && b < 0) {
            rumbo = ("S"+angulo2+"°"+"O");
        }
        else if (a > 0 && b < 0) {
            rumbo = ("S"+angulo2+"°"+"E");
        }
        return rumbo;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CoordsRectoGeo obj = new  CoordsRectoGeo();
        String coordenadasREC = "";
        String aux = "";
        Double coordx = 0.0, coordy = 0.0;
        double modulo = 0.0;
        String rumbo = "";
        String op = "";

        while (!op.equals("salir")) {
            
                System.out.println("Ingrese el par ordenado de coordenadas rectangulares (x;y)\n");
                coordenadasREC = sc.nextLine();
                aux ="";

                for (int i = 0; i < coordenadasREC.length(); i++) {
                    
                    if (coordenadasREC.charAt(i) == '(') {
                        aux = "";
                    }     
                    else if (coordenadasREC.charAt(i) == ';' ) {
                        coordx = Double.parseDouble(aux);
                        System.out.println("Valor X: "+ coordx);
                        aux = "";
                    }
                    else if (coordenadasREC.charAt(i)==')') {
                        coordy = Double.parseDouble(aux);
                        System.out.println("Valor Y: " + coordy);
                        aux="";
                    }
                    else if (i == coordenadasREC.length()-1) {
                        aux += coordenadasREC.charAt(i);
                        coordy = Double.parseDouble(aux);
                        System.out.println("Valor Y: "+ coordy);
                        aux="";
                    }
                    else if (coordenadasREC.charAt(i) == ' ') {}
                    else{
                        aux += coordenadasREC.charAt(i);
                        
                    }
                    
                }

                if (coordx == 0 && coordy > 0) {
                    modulo = coordy;
                    rumbo = "Norte";
                }
                else if (coordx == 0 && coordy < 0) {
                    modulo = Math.abs(coordy);
			        rumbo = "Sur";
                }
                else if (coordy == 0 && coordx > 0) {
                    modulo = coordx;
		    	    rumbo = "Este";
                }
                else if (coordy == 0 && coordx < 0) {
                    modulo = Math.abs(coordx);
			        rumbo = "Oeste";
                }
                else{
                    modulo = obj.calcularMODULO(coordx,coordy);
		        	rumbo = obj.calcularRUMBO(coordx,coordy);
                }
                System.out.println("\nLa coordenada rectangular " + coordenadasREC + " transformada a geográficas es:");
                System.out.printf(java.util.Locale.US, "(%.2f;%s)\n", modulo,rumbo);
                System.out.printf(java.util.Locale.US, "Modulo: %.2f\n", modulo);
                System.out.println("Rumbo: "+rumbo);

                System.out.println("\nIngrese 'salir' para cerrar el programa o cualquier otro caracter para ingresar otra coorednada" );
                op = sc.nextLine();
        }
        sc.close();
    }
}

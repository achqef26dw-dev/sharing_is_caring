package RequisitoDOSaSIETE;

import RequisitoUNO.Trayecto;

import java.util.Scanner;
import java.util.SplittableRandom;

public class CambioAsiento {

    private Trayecto tr1;
    private int hora_salidaHora;
    private int hora_salidaMinutos;
    private boolean[][] asientos;
    private double precio;
    private int num_filas;
    private int num_columnas;

    public CambioAsiento (Trayecto tr1, int hora_salidaHora, int hora_salidaMinutos, double precio, int num_filas, int num_columnas) {
        this.tr1 = tr1;
        this.hora_salidaHora = hora_salidaHora;
        this.hora_salidaMinutos = hora_salidaMinutos;
        this.precio= precio;
        this.asientos= new boolean[this.num_filas][this.num_columnas];
        this.num_filas= num_filas;
        this.num_columnas= num_columnas;
    }

    //GETTER Y SETTER para obtener el precio del asiento
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }



    //FUNCIONES
    public boolean[][] mapaAsientos () {
        boolean[][] asientos= new boolean[this.num_filas][this.num_columnas];

        return asientos;
    }

    public boolean[][] elegirAsiento (boolean[][] asientos, int fila, int columna) {

        for (int i= 0; i<asientos.length; i++) {
            for (int j= 0; j<asientos[i].length; j++) {
                asientos[fila][columna]= true;
            }
        }
        return asientos;
    }

    public boolean estaOcupado (boolean[][] asientos, int fila, int columna) {
        if (asientos[fila][columna]!= false) {
            return true;
        }
        return false;
    }

    public double cobroExtra (double precio) {
        this.precio= precio*1.05;
        System.out.println("Se le ha cobrado un 5% mas el precio de su asiento, precio final: " + this.precio + "€");
        System.out.println();
        return this.precio;
    }

    public void menuRequisito () {
        Scanner sc= new Scanner(System.in);
        System.out.println("***********CAMBIAR ASIENTO***********");

        System.out.println("Elije tu fila (0-3)");
        int fila= sc.nextInt();

        System.out.println("Elije tu columna (0-19)");
        int columna= sc.nextInt();

        boolean estaOcupado= estaOcupado(mapaAsientos(), fila, columna);
        if (estaOcupado) {
            System.out.println("Este asiento ya está ocupado");
        }
        else {
            System.out.println("Asiento remplazado con éxito");
            double precioObtenido= getPrecio();
            cobroExtra(precioObtenido);
        }
    }
}

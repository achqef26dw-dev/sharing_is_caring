import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Compra_Billetes {

    private Tren tren;
    private boolean[][] asientos; // false = libre, true = ocupado
    private String codigo;
    private Reserva reserva;

    public Compra_Billetes(Tren tren) {
        this.tren = tren;
        this.asientos = new boolean[100][4]; // false = libre por defecto
        this.codigo = codigoAleatorio();
        AsientosTren();
    }

    private void AsientosTren() {
        if (this.tren != null && this.tren.getAsientos() != null) {
            int total = this.tren.getAsientos().size();
            int indice = 0;

            for (int i = 0; i < asientos.length && indice < total; i++) {
                for (int j = 0; j < asientos[i].length && indice < total; j++) {
                    Asiento a = this.tren.getAsientos().get(indice);
                    if (a != null && !a.getDispo()) {
                        this.asientos[i][j] = true;
                    }
                    indice++;
                }
            }
        }
    }

    public Reserva iniciarCompra(Pasajero pasajero, Reserva gestorReservas, RenfeSystem sistema) {
        Scanner sc = new Scanner(System.in);

        if (this.tren == null) {
            System.err.println("Error: No se ha seleccionado ningún tren válido.");
            return null;
        }

        AsientosTren();
        int libres = contarAsientosLibres();
        int cantAsientos = 0;
        boolean valido = false;

        if (libres == 0) {
            System.out.println("Lo sentimos, no quedan asientos disponibles en este tren.");
            return null;
        }

        while (!valido) {
            System.out.print("Cantidad de asientos que desea (Disponibles: " + libres + "): ");
            if (sc.hasNextInt()) {
                cantAsientos = sc.nextInt();
                if (cantAsientos > 0 && cantAsientos <= libres) {
                    valido = true;
                } else {
                    System.out.println("Cantidad no válida o no hay tantos asientos libres.");
                }
            } else {
                System.out.println("Por favor, introduce un número válido.");
                sc.next();
            }
        }

        System.out.println("Se le asignarán de forma automática los primeros asientos disponibles:");
        String[] asientosAsignados = controladorAsientos(cantAsientos);

        Recorrido rec = this.tren.getRecorrido();
        String salida = "Origen";
        String llegada = "Destino";
        double precioBase = 25.0;
        int duracionMinutos = 120;

        if (rec != null) {
            if (rec.getEstacionIni() != null) {
                salida = rec.getEstacionIni().getNombre();
            }
            if (rec.getEstacionFin() != null) {
                llegada = rec.getEstacionFin().getNombre();
            }
            precioBase = rec.getPrecio();
            duracionMinutos = rec.getTiempo();
        }

        LocalDate fechaViaje = this.tren.getFecha();
        if (fechaViaje == null) {
            fechaViaje = LocalDate.of(2026, 1, 1);
        }

        LocalTime horaSalida = this.tren.getHoraSalida();
        if (horaSalida == null) {
            horaSalida = LocalTime.of(0, 0);
        }
        LocalTime horaLlegada = horaSalida.plusMinutes(duracionMinutos);

        this.reserva = new Reserva(pasajero, this.tren, salida, llegada, fechaViaje, horaSalida, horaLlegada);
        this.codigo = this.reserva.getCOD();

        for (int i = 0; i < asientosAsignados.length; i++) {
            String codAsiento = asientosAsignados[i];
            this.reserva.anadirAsiento(codAsiento, precioBase);
            ocuparEnListaTren(codAsiento, precioBase);
        }

        if (pasajero != null) {
            pasajero.anadirReserva(this.reserva);
        }
        if (gestorReservas != null) {
            gestorReservas.registrarReserva(this.reserva);
        }
        if (sistema != null) {
            sistema.addReserve(this.reserva);
        }

        System.out.println("Compra realizada con éxito. Código de reserva: " + this.codigo);
        return this.reserva;
    }

    private void ocuparEnListaTren(String codAsiento, double precioBase) {
        if (this.tren == null || this.tren.getAsientos() == null) {
            return;
        }

        boolean encontrado = false;
        for (int i = 0; i < this.tren.getAsientos().size(); i++) {
            Asiento a = this.tren.getAsientos().get(i);
            if (a != null && a.getModelo() != null && a.getModelo().equalsIgnoreCase(codAsiento)) {
                a.ocuparAsiento();
                encontrado = true;
            }
        }

        if (!encontrado) {
            Asiento nuevo = new Asiento(codAsiento, precioBase);
            nuevo.ocuparAsiento();
            this.tren.getAsientos().add(nuevo);
        }
    }

    public void comprarAsientos() {
        iniciarCompra(null, null, null);
    }

    private int contarAsientosLibres() {
        int contador = 0;
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                if (!asientos[i][j]) {
                    contador++;
                }
            }
        }
        return contador;
    }

    private String[] controladorAsientos(int cantidad) {
        String[] asignados = new String[cantidad];
        char[] letras = {'A', 'B', 'C', 'D'};
        int asignadosCount = 0;

        // Si es par, buscamos primero asientos pares de la misma fila
        if (cantidad % 2 == 0) {
            for (int i = 0; i < asientos.length && asignadosCount < cantidad; i++) {
                for (int j = 0; j < asientos[i].length - 1 && asignadosCount < cantidad; j++) {
                    if (!asientos[i][j] && !asientos[i][j + 1]) {
                        asientos[i][j] = true;
                        asientos[i][j + 1] = true;

                        String pos1 = (i + 1) + "" + letras[j];
                        String pos2 = (i + 1) + "" + letras[j + 1];

                        asignados[asignadosCount] = pos1;
                        asignadosCount++;
                        asignados[asignadosCount] = pos2;
                        asignadosCount++;

                        System.out.println("Asiento asignado: " + pos1);
                        System.out.println("Asiento asignado: " + pos2);

                        j++;
                    }
                }
            }
        }

        // Si es impar, o quedaron pares sueltos, asignamos los primeros libres
        for (int i = 0; i < asientos.length && asignadosCount < cantidad; i++) {
            for (int j = 0; j < asientos[i].length && asignadosCount < cantidad; j++) {
                if (!asientos[i][j]) {
                    asientos[i][j] = true;
                    String pos = (i + 1) + "" + letras[j];
                    asignados[asignadosCount] = pos;
                    asignadosCount++;
                    System.out.println("Asiento asignado: " + pos);
                }
            }
        }

        return asignados;
    }

    private String codigoAleatorio() {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String codigoGen = "";
        for (int i = 0; i < 8; i++) {
            int num = (int) (Math.random() * caracteres.length());
            codigoGen += caracteres.charAt(num);
        }
        return codigoGen;
    }

    public String getCodigo() {
        return codigo;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public Tren getTren() {
        return tren;
    }
}
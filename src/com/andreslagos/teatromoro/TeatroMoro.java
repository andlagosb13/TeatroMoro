package com.andreslagos.teatromoro;

import java.util.Scanner;
        
public class TeatroMoro {
    static final String NOMBRE_TEATRO = "Teatro Moro";
    static final int CAPACIDAD_SALA = 20;
    static final double PRECIO_ENTRADA = 7500.0;
    
    static int asientosDisponibles = CAPACIDAD_SALA;
    static int asientosReservados = 0;
    static int asientosVendidos = 0;
    
    private final Asiento[] asientos;
    
    public TeatroMoro() {
        asientos = new Asiento[CAPACIDAD_SALA];
        for (int i = 0; i < CAPACIDAD_SALA; i++){
            asientos[i] = new Asiento(i + 1);
        }
    }
    public void iniciarSistema() {
        try (Scanner scanner = new Scanner(System.in)){
            int opcion;
        }
        
        do {
            System.out.println("\n--- BIENVENIDO AL " + NOMBRE_TEATRO + " ---");
            System.out.println("Asientos Disponibles: " + asientosDisponibles + " | Reservados: " + asientosReservados + " | Vendidos: " + asientosVendidos);
            System.out.println("1. Reservar un asiento");
            System.out.println("2. Modificar una reserva");
            System.out.println("3. Comprar entradas");
            System.out.println("4. Imprimir boleta (para un asiento ya comprado)");
            System.out.println("5. Ver estado de todos los asientos");
            System.out.println("6. Salir");
            System.out.println("Seleccione una opcion: ");
            
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    reservarAsiento(scanner);
                    break;
                case 2:
                    modificarReserva(scanner);
                    break;
                case 3:
                    comprarEntradas(scanner);
                    break;
                case 4:
                    imprimirBoleta(scanner);
                    break;
                case 5:
                    mostrarAsientos();
                    break;
                case 6:
                    System.out.println("Gracias por visitar " + NOMBRE_TEATRO + ". ¡Vuelva pronto!");
                    break;
                default:
                    System.out.println("Opcion no valida. Por favor; intente de nuevo.");
            }
        }while (opcion !=6);
        
        scanner.close();
        }
    public void mostrarAsiento() {
        System.out.println("\n--- Estado de los Asientos ---");
        for (int i = 0; i < asientos.length; i++) {
            System.out.println("A" + asientos[i].getNumero() + "[" + asientos[i].getEstado().charAt(0) + "] \t");
            if ((i + 1) % 5 == 0){
                System.out.println();
            }
        }
        System.out.println("----------------------------");
        System.out.println("D=Disponible, R=Reservado, V=Vendido");
    }
    public void reservarAsiento(Scanner scanner) {
        mostrarAsientos();
        System.out.print("Ingrese el numero de asiento que desea reservar: ");
        int numAsiento = scanner.nextInt();
        
        if (numAsiento < 1 || numAsiento > CAPACIDAD_SALA){
            System.out.println("Error: El numero de asiento no es valido.");
            return;
        }
        Asiento asientoSeleccionado = asientos[numAsiento - 1];
        if (asientoSeleccionado.getEstado().equals("Disponible")){
            asientoSeleccionado.setEstado("Reservado");
            asientosDisponibles--;
            asientosReservados++;
            System.out.println("¡Asiento " + numAsiento + " reservado con exito!");
        }else{
            System.out.println("Error: El asiento " + numAsiento + " ya esta " + asientoSeleccionado.getEstado().toLowerCase() + ".");
        }
    }
    public void modificarReserva(Scanner scanner){
        System.out.print("Ingrese el numero del asiento reservado que desea cambiar: ");
        int numAsientoAntiguo = scanner.nextInt();
        
        if (numAsientoAntiguo < 1 || numAsientoAntiguo > CAPACIDAD_SALA){
            System.out.println("Error: El numero de asiento no es valido.");
            return;
        }
        
        Asiento asientoAntiguo = asientos[numAsientoAntiguo - 1];
        if (!asientoAntiguo.getEstado().equals("Reservado")){
            System.out.println("Error: El asiento " + numAsientoAntiguo + " no se encuentra reservado.");
            return;
        }
        
        mostrarAsientos();
        System.out.print("Ingrese el nuevo numero de asiento que desea: ");
        int numAsientoNuevo = scanner.nextInt();
        
        if (numAsientoNuevo < 1 || numAsientoNuevo > CAPACIDAD_SALA){
            System.out.println("Error: El numero de asiento nuevo no es valido.");
            return;
        }
        
        Asiento asientoNuevo = asientos[numAsientoNuevo - 1];
        if (asientoNuevo.getEstado().equals("Disponible")){
            asientoAntiguo.setEstado("Disponible");
            asientoNuevo.setEstado("Reservado");
            System.out.println("¡Reserva modificada con exito! Asiento " + numAsientoAntiguo + " Liberado, asiento " + numAsientoNuevo + " reservado.");
        } else{
            System.out.println("Error: El nuevo asiento seleccionado no esta disponible.");
        }
    }
    public void comprarEntradas(Scanner scanner){
        mostrarAsientos();
        System.out.print("Ingrese el numero de asiento que desea comprar (puede ser uno disponible o reservado): ");
        int numAsiento = scanner.nextInt();
        
        Asiento asientoParaComprar = asientos[numAsiento - 1];
        
        if (asientoParaComprar.getEstado().equals("Disponible") || asientoParaComprar.getEstado().equals("Reservado")){
            boolean eraReservado = asientoParaComprar.getEstado().equals("Reservado");
            
            asientoParaComprar.setEstado("Vendido");
            
            if (eraReservado){
                asientosReservados--;
            }else{
                asientosDisponibles--;
            }
            asientosVendidos++;
            
            System.out.println("¡Compra realizada con exito para el asiento " + numAsiento + "!");
            generarBoleta(numAsiento, 1);
        }else{
            System.out.println("Error: Este asiento ya ha sido vendido.");
        }
    }
    
    public void imprimirBoleta(Scanner scanner){
        System.out.print("Ingrese el numero del asiento comprado para generar su boleta: ");
        int numAsiento = scanner.nextInt();
        
        if (numAsiento < 1 || numAsiento > CAPACIDAD_SALA){
            System.out.println("Error: Numero de asiento no valido.");
            return;
        }
        
        Asiento asiento = asientos[numAsiento-1];
        if(asiento.getEstado().equals("Vendido")){
            generarBoleta(numAsiento, 1);
        }else{
            System.out.println("Error: El asiento " + numAsiento + " no ha sido comprado.");
        }
    }
    
    private void generarBoleta(int numAsiento, int cantidad){
        double costoTotal = PRECIO_ENTRADA * cantidad;
        String ubicacionAsiento = "Fila " + ((numAsiento - 1) / 5 + 1) + ", Asiento " + numeroAsiento;
        
        System.out.println("\n========= BOLETA ========");
        System.out.println("Teatro: " + NOMBRE_TEATRO);
        System.out.println("Ubicacion: " + ubicacionAsiento);
        System.out.println("Cantidad de Entradas: " + cantidad);
        System.out.println("Costo Total: $" + costoTotal);
        System.out.println("============================\n");
    }
    
    public static void main(String[] args){
        TeatroMoro sistema = new TeatroMoro();
        sistema.iniciarSistema();
    }
}
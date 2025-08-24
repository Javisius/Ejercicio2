import java.util.Scanner;

public class main {

    
    private static controlador ctrl;
    private static Scanner sc;

    public static void main(String[] args) {
        
        int maxSalones = 20;
        int maxReservas = 200;

        ctrl = new controlador(maxSalones, maxReservas);
        sc = new Scanner(System.in);

        int opcion;
        do {
            opcion = mostrarMenu();
            switch (opcion) {
                case 1 -> opcionAgregarSalon();
                case 2 -> opcionListarSalones();
                case 3 -> opcionCrearReserva();
                case 4 -> opcionListarReservas();
                case 0 -> System.out.println("saliendo del sistema");
                default -> System.out.println("opcion invalida. intenta de nuevo.");
            }
            System.out.println(); 
        } while (opcion != 0);

        sc.close();
    }

    
    private static int mostrarMenu() {
        System.out.println("----- sistema de reservas -----");
        System.out.println("1) agregar salon");
        System.out.println("2) listar salones");
        System.out.println("3) crear reserva");
        System.out.println("4) listar reservas");
        System.out.println("0) salir");
        System.out.print("elige una opcion: ");
        return leerEntero();
    }

    
    private static void opcionAgregarSalon() {
        System.out.println("--- agregar salon ---");
        System.out.print("numero del salon: ");
        int numero = leerEntero();

        System.out.print("tipo (pequeño/mediano/grande): ");
        String tipo = leerTexto();

        System.out.print("capacidad: ");
        int capacidad = leerEntero();

        System.out.print("costo por hora: ");
        double costoHora = leerDouble();

        salon s = new salon(numero, tipo, capacidad, costoHora);
        boolean ok = ctrl.agregarSalon(s);
        if (ok) System.out.println("salon agregado");
        else System.out.println("no hay espacio para mas salones.");
    }

    
    private static void opcionListarSalones() {
        System.out.println("--- lista de salones ---");
        ctrl.listarSalones();
    }

    
    private static void opcionCrearReserva() {
        System.out.println("--- crear reserva ---");
        System.out.print("cliente (nombre - contacto): ");
        String cliente = leerTexto();

        System.out.print("número del salón a reservar: ");
        int numeroSalon = leerEntero();

        System.out.print("fecha (año-mes-dia): ");
        String fecha = leerTexto();

        System.out.print("horas: ");
        int horas = leerEntero();

        System.out.print("asistentes: ");
        int asistentes = leerEntero();

        boolean ok = ctrl.crearReserva(cliente, numeroSalon, fecha, horas, asistentes);
        if (ok) System.out.println("reserva creada con éxito.");
        else System.out.println("no se pudo crear la reserva (revise numero de salon o espacio disponible).");
    }

    
    private static void opcionListarReservas() {
        System.out.println("--- lista de reservas ---");
        ctrl.listarReservas();
    }

    
    private static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("ingresa un numero valido: ");
            sc.next(); 
        }
        int val = sc.nextInt();
        sc.nextLine(); 
        return val;
    }

    private static double leerDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("ingresa un número (decimal) válido: ");
            sc.next(); 
        }
        double val = sc.nextDouble();
        sc.nextLine(); 
        return val;
    }

    private static String leerTexto() {
        String txt = sc.nextLine();
        while (txt.trim().isEmpty()) {
            System.out.print("no puede estar vacio, vuelve a escribir: ");
            txt = sc.nextLine();
        }
        return txt.trim();
    }
}

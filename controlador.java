public class controlador {

    
    private salon[] salones;        
    private reserva[] reservas;     
    private int contadorSalones;    
    private int contadorReservas;   
    private int nextReservaId;      

    
    public controlador(int maxSalones, int maxReservas) {
        salones = new salon[maxSalones];
        reservas = new reserva[maxReservas];
        contadorSalones = 0;
        contadorReservas = 0;
        nextReservaId = 1; 
    }

    
    public boolean agregarSalon(salon s) {
        if (contadorSalones < salones.length) {
            salones[contadorSalones] = s;
            contadorSalones++;
            return true;
        }
        return false; 
    }

    public void listarSalones() {
        if (contadorSalones == 0) {
            System.out.println("No hay salones registrados.");
        } else {
            for (int i = 0; i < contadorSalones; i++) {
                System.out.println((i + 1) + ". " + salones[i]);
            }
        }
    }

    public salon buscarSalonPorNumero(int numero) {
        for (int i = 0; i < contadorSalones; i++) {
            if (salones[i].getNumero() == numero) {
                return salones[i];
            }
        }
        return null; 
    }

    
    public boolean crearReserva(String cliente, int numeroSalon, String fecha, int horas, int asistentes) {
        if (contadorReservas < reservas.length) {
            salon s = buscarSalonPorNumero(numeroSalon);
            if (s == null) {
                System.out.println("El salón con número " + numeroSalon + " no existe.");
                return false;
            }
            reserva r = new reserva(nextReservaId, cliente, s, fecha, horas, asistentes);
            reservas[contadorReservas] = r;
            contadorReservas++;
            nextReservaId++;
            return true;
        }
        return false;
    }

    public void listarReservas() {
        if (contadorReservas == 0) {
            System.out.println("No hay reservas registradas.");
        } else {
            for (int i = 0; i < contadorReservas; i++) {
                System.out.println((i + 1) + ". " + reservas[i]);
            }
        }
    }
}

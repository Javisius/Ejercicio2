public class salon {

    
    private int numero;        
    private String tipo;       
    private int capacidad;     
    private double costoHora;  

    
    public salon(int numero, String tipo, int capacidad, double costoHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.costoHora = costoHora;
    }

    
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public double getCostoHora() {
        return costoHora;
    }

    public void setCostoHora(double costoHora) {
        this.costoHora = costoHora;
    }

    
    @Override
    public String toString() {
        return "Salon { " +
               "numero=" + numero +
               ", tipo='" + tipo + '\'' +
               ", capacidad=" + capacidad +
               ", costoHora=" + costoHora +
               " }";
    }
}

public class reserva {

    
    private int id;              
    private String cliente;      
    private salon salon;         
    private String fecha;        
    private int horas;           
    private int asistentes;      
    private double costoTotal;   

    
    public reserva(int id, String cliente, salon salon, String fecha, int horas, int asistentes) {
        this.id = id;
        this.cliente = cliente;
        this.salon = salon;
        this.fecha = fecha;
        this.horas = horas;
        this.asistentes = asistentes;
        this.costoTotal = calcularCosto(); 
    }

    // ===== Getters y Setters =====
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public salon getSalon() { return salon; }
    public void setSalon(salon salon) {
        this.salon = salon;
        this.costoTotal = calcularCosto(); 
    }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public int getHoras() { return horas; }
    public void setHoras(int horas) {
        this.horas = horas;
        this.costoTotal = calcularCosto(); 
    }

    public int getAsistentes() { return asistentes; }
    public void setAsistentes(int asistentes) { this.asistentes = asistentes; }

    public double getCostoTotal() { return costoTotal; }
    public void setCostoTotal(double costoTotal) { this.costoTotal = costoTotal; }

    
    public double calcularCosto() {
        if (salon == null) return 0.0;
        return horas * salon.getCostoHora();
    }

    
    @Override
    public String toString() {
        return "reserva { " +
               "id=" + id +
               ", cliente='" + cliente + '\'' +
               ", salon=" + (salon != null ? salon.getNumero() : "sin salon") +
               ", fecha='" + fecha + '\'' +
               ", horas=" + horas +
               ", asistentes=" + asistentes +
               ", costoTotal=" + costoTotal +
               " }";
    }
}

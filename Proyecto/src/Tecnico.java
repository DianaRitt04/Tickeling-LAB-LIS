public class Tecnico {
    private String idTecnico;
    private String nombre;
    private String especialidad;
    private boolean disponible; // Nuevo: Control de disponibilidad

    public Tecnico(String idTecnico, String nombre, String especialidad) {
        this.idTecnico = idTecnico;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.disponible = true; // Por defecto, disponible al iniciar
    }

    public String getIdTecnico(){ 
        return idTecnico; 
    }

    public String getNombre(){
        return nombre; 
    }

    public String getEspecialidad(){
        return especialidad;
    }

    public boolean isDisponible(){
        return disponible; 
    }

    public void setNombre(){
        this.nombre = nombre;
    }

    public void setEspecialidad(){
        this.especialidad = especialidad;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Especialidad: %s | Disponible: %s", 
                              idTecnico, nombre, especialidad, disponible ? "Sí" : "No");
    }
}
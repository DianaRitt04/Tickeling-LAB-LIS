import java.time.LocalDateTime;

public class Incidencia {
    private String idIncidencia;
    private String descripcion;
    private LocalDateTime fechaReporte;
    
    private Usuario reportadoPor;
    private Tecnico asignadoA;
    private Equipo equipoAsociado;
    
    private Estado estado;
    private Prioridad prioridad;
    private TipoFalla tipoFalla;

    public Incidencia(String id, String desc, Usuario reportero, Equipo equipo, TipoFalla tipo) {
        this.idIncidencia = id;
        this.descripcion = desc;
        this.reportadoPor = reportero;
        this.equipoAsociado = equipo;
        this.tipoFalla = tipo;
        this.fechaReporte = LocalDateTime.now();
        this.estado = Estado.ABIERTA;
        this.prioridad = Prioridad.BAJA;
    }
    
    // --- Métodos de Gestión/Setters ---
    public void setEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
    }
    
    // Se usa setAsignadoA para asignar al técnico y actualizar la prioridad
    public void setAsignadoA(Tecnico tecnico, Prioridad prioridad) {
        this.asignadoA = tecnico;
        this.prioridad = prioridad;
        this.setEstado(Estado.EN_PROCESO);
    }
    
    // --- Getters ---
    public String getIdIncidencia() { 
        return idIncidencia;  
    }

    public Estado getEstado() { 
        return estado; 
    }

    public Prioridad getPrioridad() {
        return prioridad; 
    }

    public TipoFalla getTipoFalla() { 
        return tipoFalla; 
    }

    public String getReportadoPorNombre() { 
        return reportadoPor.getNombre(); 
    }

    public Tecnico getAsignadoA() { 
        return asignadoA; 
    } 

    @Override
    public String toString() {
        String tecnicoNombre = (asignadoA != null) ? asignadoA.getNombre() : "Pendiente";
        return String.format("ID: %s | Estado: %s | Prioridad: %s | Tipo: %s | Equipo: %s | Asignado: %s",
             idIncidencia, estado, prioridad, tipoFalla, equipoAsociado.getIdEquipo(), tecnicoNombre);
    }
}
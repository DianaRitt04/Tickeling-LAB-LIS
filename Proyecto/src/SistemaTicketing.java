import java.util.ArrayList;
import java.util.List;

public class SistemaTicketing {
    private List<Incidencia> incidencias = new ArrayList<>();
    private List<Tecnico> tecnicos = new ArrayList<>();
    private int contadorIncidencias = 1;
    
    public SistemaTicketing() {
        // Inicialización de datos de prueba
        tecnicos.add(new Tecnico("T001", "Ana Gomez", "Hardware"));
        tecnicos.add(new Tecnico("T002", "Luis Perez", "Software"));
    }

    // --- MÉTODOS DE BÚSQUEDA SIN OPTIONAL (Lógica simple y segura) ---
    
    private Incidencia buscarIncidencia(String idIncidencia) {
        for (Incidencia i : incidencias) {
            if (i.getIdIncidencia().equals(idIncidencia)) {
                return i;
            }
        }
        return null;
    }

    private Tecnico buscarTecnico(String idTecnico) {
        for (Tecnico t : tecnicos) {
            if (t.getIdTecnico().equals(idTecnico)) {
                return t;
            }
        }
        return null;
    }
    
    // --- MÉTODOS DE GESTIÓN ---

    public Incidencia registrarIncidencia(Usuario reportero, Equipo equipo, String descripcion, TipoFalla tipo) {
        String newId = "INC-" + String.format("%04d", contadorIncidencias++);
        Incidencia nuevaIncidencia = new Incidencia(newId, descripcion, reportero, equipo, tipo);
        incidencias.add(nuevaIncidencia);
        return nuevaIncidencia;
    }

    // Método Modificado: Asigna SOLO si el técnico está DISPONIBLE
    public boolean asignarTecnico(String idIncidencia, String idTecnico, Prioridad prioridad) {
        Incidencia inc = buscarIncidencia(idIncidencia);
        Tecnico tec = buscarTecnico(idTecnico);

        if (inc != null && tec != null) {
            // 1. **VERIFICACIÓN DE DISPONIBILIDAD**
            if (!tec.isDisponible()) {
                System.out.println("Error: El técnico " + tec.getNombre() + " no está disponible actualmente.");
                return false;
            }
            
            // 2. Asignación y cambio de estado
            inc.setAsignadoA(tec, prioridad); 
            
            // 3. **MARCAR AL TÉCNICO COMO OCUPADO**
            tec.setDisponible(false); 
            
            System.out.println("Incidencia " + idIncidencia + " asignada a " + tec.getNombre() + " (Ahora Ocupado).");
            return true;
        }
        
        System.out.println("Error: Incidencia o Técnico no encontrado. No se pudo asignar.");
        return false;
    }
    
    // Método Modificado: Libera al técnico cuando la incidencia se resuelve
    public boolean cambiarEstado(String idIncidencia, Estado nuevoEstado) {
        Incidencia inc = buscarIncidencia(idIncidencia);
            
        if (inc != null) {
            // **LÓGICA DE LIBERACIÓN DE TÉCNICO**
            if ((nuevoEstado == Estado.FINALIZADA || nuevoEstado == Estado.CERRADA) && inc.getAsignadoA() != null) {
                Tecnico tec = inc.getAsignadoA();
                tec.setDisponible(true); // El técnico queda disponible para otra tarea
                System.out.println("El técnico " + tec.getNombre() + " ha sido liberado.");
            }
            
            inc.setEstado(nuevoEstado);
            System.out.println("Estado de incidencia " + idIncidencia + " actualizado a " + nuevoEstado);
            return true;
        }
        System.out.println("Error: Incidencia " + idIncidencia + " no encontrada.");
        return false;
    }

    public List<Incidencia> filtrarPorEstado(Estado estado) {
        List<Incidencia> filtradas = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (i.getEstado() == estado) {
                filtradas.add(i);
            }
        }
        return filtradas;
    }

    
    public List<Tecnico> getTecnicos() {
        return tecnicos; 
    }

    public List<Incidencia> getIncidencias() { 
        return incidencias; 
    }
}
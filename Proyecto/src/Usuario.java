public class Usuario {
    private String idUsuario;
    private String nombre;
    private String tipo;

    public Usuario(String idUsuario, String nombre, String tipo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getIdUsuario(){ 
        return idUsuario; 
    }

    public String getNombre(){ 
        return nombre;
    }

    public String getTipo(){
        return tipo;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

}
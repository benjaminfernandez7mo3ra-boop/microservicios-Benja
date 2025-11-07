package gestion.tareas.dto;

public class TareasDto {

    private Long id;
    private String nombre;
    private boolean completada;
    private String descripcion;

    public TareasDto() {

    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isCompletada() {
        return completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public TareasDto(Long id, String nombre, boolean completada, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.completada = completada;
        this.descripcion = descripcion;
    }
}

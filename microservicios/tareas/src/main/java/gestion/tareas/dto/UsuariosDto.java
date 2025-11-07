package gestion.tareas.dto;

public class UsuariosDto {
    private Long UsuariosId;
    private String nombre;
    private String email;

    public Long getUsuariosId() {return UsuariosId;}

    public String getNombre() {return nombre;}

    public String getEmail() {return email;}

    public void setUsuariosId(Long usuariosId) {UsuariosId = usuariosId;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public void setEmail(String email) {this.email = email;}

    public UsuariosDto(Long usuariosId, String nombre, String email) {
        UsuariosId = usuariosId;
        this.nombre = nombre;
        this.email = email;
    }
}


package gestion.tareas.dto;

public class RespuestaDto {
    private TareasDto nombreTarea;
    private UsuariosDto nombreUsuario;

    public RespuestaDto() {

    }

    public TareasDto getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(TareasDto nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public UsuariosDto getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(UsuariosDto nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public RespuestaDto(TareasDto nombreTarea, UsuariosDto nombreUsuario) {
        this.nombreTarea = nombreTarea;
        this.nombreUsuario = nombreUsuario;
    }
}

package gestion.tareas.Service;

import gestion.tareas.Entity.Tareas;
import gestion.tareas.dto.RespuestaDto;

public interface TareasService {
    Tareas saveTareas(Tareas tareas);
    RespuestaDto getTareas(Long tareasId);
}

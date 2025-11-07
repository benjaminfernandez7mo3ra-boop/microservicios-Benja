package gestion.tareas.Service;


import gestion.tareas.Cliente.ClienteUsuario;
import gestion.tareas.Entity.Tareas;
import gestion.tareas.Repository.TareasRepository;
import gestion.tareas.dto.RespuestaDto;
import gestion.tareas.dto.TareasDto;
import gestion.tareas.dto.UsuariosDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class TareasServiceImpl implements TareasService{

    @Autowired
    private TareasRepository tareasRepository;
    private ClienteUsuario clienteusuario;
    public List<Tareas> listarTareas() {
        return tareasRepository.findAll();
    }

    public Optional<Tareas> obtenerId(Long id) {
        return tareasRepository.findById(id);
    }

    public Tareas crearTareas(Tareas tarea) {
        return tareasRepository.save(tarea);
    }

    public void eliminarTarea(Long id) {
        tareasRepository.deleteById(id);
    }

    public Tareas actualizarTarea(Long id, Tareas nuevaTarea) {
        return tareasRepository.findById(id).map(tarea -> {
            tarea.setNombre(nuevaTarea.getNombre());
            tarea.setDescripcion(nuevaTarea.getDescripcion());
            tarea.setCompletada(nuevaTarea.isCompletada());
            return tareasRepository.save(tarea);
        }).orElseGet(() -> {
            nuevaTarea.setId(id);
            return tareasRepository.save(nuevaTarea);
        });
    }

    @Override
    public Tareas saveTareas(Tareas tareas){
        return  tareasRepository.save(tareas);
    }

    @Override
    public RespuestaDto getTareas(Long idUsuario){
        RespuestaDto respuestaDto = new RespuestaDto();
        Tareas tareas = tareasRepository.findById(idUsuario).get();
        TareasDto tareasDto = mapToTareas(tareas);
        respuestaDto.setNombreTarea(tareasDto);

        UsuariosDto usuarioDto = clienteusuario.getUsuariosById(tareas.getId());
        respuestaDto.setNombreUsuario(usuarioDto);

        return respuestaDto;
    }

    private TareasDto mapToTareas(Tareas tareas){
        TareasDto tareasDto = new TareasDto();
        tareasDto.setId(tareas.getId());
        tareasDto.setNombre(tareas.getNombre());
        tareasDto.setCompletada(tareas.isCompletada());
        tareasDto.setDescripcion(tareas.getDescripcion());
        return tareasDto;
    }

}

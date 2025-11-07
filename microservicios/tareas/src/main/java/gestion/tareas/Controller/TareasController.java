package gestion.tareas.Controller;

import gestion.tareas.Entity.Tareas;
import gestion.tareas.Service.TareasServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/tareas")
@Controller

public class TareasController{

    @Autowired
    private TareasServiceImpl tareasServiceImpl;


    @GetMapping("/{id}")
    public ResponseEntity<Tareas> obtenerPorId(@PathVariable long id){
        return tareasServiceImpl.obtenerId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public List<Tareas> obtenerTareas(){
        return tareasServiceImpl.listarTareas();
    }


    @PostMapping
    public Tareas crear(@RequestBody Tareas tarea) {
        return tareasServiceImpl.crearTareas(tarea);
    }


    @PutMapping("{id}")
    public ResponseEntity<Tareas> actualizar(@PathVariable Long id, @RequestBody Tareas tarea){
        return ResponseEntity.ok(tareasServiceImpl.actualizarTarea(id,tarea));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        tareasServiceImpl.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Tareas> saveTareas(@RequestBody Tareas tareas){
        Tareas 
    }


}



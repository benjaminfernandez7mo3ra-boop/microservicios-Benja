package gestion.tareas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import gestion.tareas.Entity.Tareas;
import org.springframework.stereotype.Repository;

@Repository
public interface TareasRepository extends JpaRepository<Tareas, Long> {

}

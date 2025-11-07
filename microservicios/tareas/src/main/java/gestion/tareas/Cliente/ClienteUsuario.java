package gestion.tareas.Cliente;

import gestion.tareas.dto.UsuariosDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservice-department", url = "/localhost:8082/api/Usuarios")

public interface ClienteUsuario {
    @GetMapping("/{id}")
    UsuariosDto getUsuariosById(@PathVariable Long id);
}

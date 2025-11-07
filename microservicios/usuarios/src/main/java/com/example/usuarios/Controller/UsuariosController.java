package com.example.usuarios.Controller;

import com.example.usuarios.Service.UsuariosService;
import com.example.usuarios.modelo.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/usuarios")

public class UsuariosController {

    @Autowired
    private UsuariosService usuariosService;


    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable long id){
        return usuariosService.ObtenerId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public List<Usuario> obtenerUsuario(){
        System.out.println("usuarios");
        return usuariosService.ListarUsuarios();

    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario){
        return usuariosService.crearUsuarios(usuario);
    }

    @PutMapping
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario usuario){
        return ResponseEntity.ok(usuariosService.actualizarUsuario(id, usuario));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> eliminar(@PathVariable Long id){
        usuariosService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }

}
package com.example.usuarios.Service;

import com.example.usuarios.Repository.UsuarioRepository;
import com.example.usuarios.modelo.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marca la clase como un componente de servicio de Spring
public class UsuariosService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> ListarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> ObtenerId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario crearUsuarios(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public void eliminarUsuario(Long id){
        usuarioRepository.deleteById(id);
    }

    public Optional<Usuario> findById(Long id){
        return usuarioRepository.findById(id);
    }

    public Usuario actualizarUsuario(Long id, Usuario nuevoUsuario) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(nuevoUsuario.getNombre());
            usuario.setEmail(nuevoUsuario.getEmail());
            return  usuarioRepository.save(usuario);
        }).orElseGet(() -> {
            nuevoUsuario.setId(id);
            return usuarioRepository.save(nuevoUsuario);
        });
    }


    }
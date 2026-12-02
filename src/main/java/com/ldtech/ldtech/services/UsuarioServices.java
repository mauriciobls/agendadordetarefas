package com.ldtech.ldtech.services;

import com.ldtech.ldtech.infraestructory.entity.Usuario;
import com.ldtech.ldtech.infraestructory.repository.RepositoryUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServices {
    private  RepositoryUsuario repositoryUsuario;

    @Autowired
   public UsuarioServices(RepositoryUsuario repositoryUsuario){
       this.repositoryUsuario = repositoryUsuario;
   }
    public Usuario salvarUsuario(Usuario usuario){
        return repositoryUsuario.save(usuario);
    }
     public List<Usuario> buscarTodosUsuarios(){
       return  repositoryUsuario.findAll();
     }
     public Optional<Usuario> buscarUsuarioPorId(long id){
       return repositoryUsuario.findById(id);
    }
    public Usuario buscarUsuarioPorEmail(String email){

        return repositoryUsuario.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void  delete(long id){
       try {
           repositoryUsuario.deleteById(id);
       } catch (Exception e) {
           e.getMessage();
       }
    }
}

package com.ldtech.ldtech.controller;


import com.ldtech.ldtech.infraestructory.entity.Usuario;
import com.ldtech.ldtech.infraestructory.repository.RepositoryUsuario;
import com.ldtech.ldtech.services.UsuarioServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/usuario")
public class UsuarioController {
    private final RepositoryUsuario repositoryUsuario;
    private  final UsuarioServices usuarioServices;

    public UsuarioController(RepositoryUsuario repositoryUsuario, UsuarioServices usuarioServices) {
        this.repositoryUsuario = repositoryUsuario;
        this.usuarioServices = usuarioServices;
    }
    @PostMapping(value = "salvarUsuario")
    @ResponseBody
    public ResponseEntity<Void> SalvarUsuario(Usuario usuario){
        usuarioServices.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

}

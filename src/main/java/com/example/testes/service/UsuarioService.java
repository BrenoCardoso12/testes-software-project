package com.example.testes.service;

import com.example.testes.model.Usuario;
import com.example.testes.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public Usuario salvar(Usuario usuario){
        if(usuario.getNome() == null || usuario.getNome().isEmpty()){
            throw new RuntimeException("Nome obrigatório");
        }
        return repository.save(usuario);
    }
}

package com.javanauta.cadastro_usuario.business;

import com.javanauta.cadastro_usuario.infrastructure.entitys.Usuario;
import com.javanauta.cadastro_usuario.infrastructure.repositoty.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service

public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario){
        //Metodo para salvar usuario
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email){
        //Busca usuario por email
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    //Deleta usuario por email
    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer id, Usuario usuario){
        Usuario usuarioEntitys = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado")
        );
        //Ver quais os dados que o usuario passou e atualizar
        //Os que nao forem passados mantem
        Usuario usuarioAtualizado = Usuario.builder()

                .email(usuario.getEmail() != null ?
                        usuario.getEmail() : usuarioEntitys.getEmail())

                .nome(usuario.getNome() != null ?
                        usuario.getNome() : usuarioEntitys.getNome())
                .id(usuarioEntitys.getId())
                .build();

        repository.saveAndFlush(usuarioAtualizado);
    }
}

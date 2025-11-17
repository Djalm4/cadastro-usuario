package com.javanauta.cadastro_usuario.infrastructure.repositoty;

import com.javanauta.cadastro_usuario.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

//Chama Jpa pq ja tem metodos prontos para usar (Add, Renomear, Remover)
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}

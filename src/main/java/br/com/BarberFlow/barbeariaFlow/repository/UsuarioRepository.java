package br.com.BarberFlow.barbeariaFlow.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import br.com.BarberFlow.barbeariaFlow.model.Usuario;

/**
 * Repositório responsável pelas operações de persistência (CRUD) da entidade Usuario.
 */
public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
    
    // Consulta derivada: busca um usuário no banco pelo e-mail informado
    Usuario findByEmail(String email);

    @Query(value = "SELECT * FROM barberflow.usuario WHERE email = :email AND senha = :senha", nativeQuery = true)
Usuario login(
    @Param("email") String email,
    @Param("senha") String senha);

}

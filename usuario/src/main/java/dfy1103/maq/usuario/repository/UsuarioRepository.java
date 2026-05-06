package dfy1103.maq.usuario.repository;

import dfy1103.maq.usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query("SELECT l FROM Libro WHERE l.appaterno = :apellido_pat")
    List<Usuario> findByAppaterno(@Param("apellido_pat") String apellido_pat);

    @Query("SELECT l FROM Libro WHERE l.apmaterno = :apellido_mat")
    List<Usuario> findByApellidoMaterno(@Param("apellido_mat") String apellido_mat);


}
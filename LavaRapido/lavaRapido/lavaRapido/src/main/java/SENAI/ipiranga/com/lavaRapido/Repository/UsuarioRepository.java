package SENAI.ipiranga.com.lavaRapido.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.ipiranga.com.lavaRapido.Model.Usuario;

@Repository

public interface UsuarioRepository extends JpaRepository <Usuario,Long>{

	public List<Usuario> findByNomeContainingIgnoreCase(String nome);
	public Optional<Usuario> findByUsuarioAndSenha(String usuario, String senha);
	public Optional<Usuario> findByUsuario(String usuario);
	

}

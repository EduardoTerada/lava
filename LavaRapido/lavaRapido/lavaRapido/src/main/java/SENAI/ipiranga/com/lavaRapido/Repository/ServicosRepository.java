package SENAI.ipiranga.com.lavaRapido.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;
import SENAI.ipiranga.com.lavaRapido.Model.Servicos;

@Repository
public interface ServicosRepository extends JpaRepository<Servicos, Long>{
	
	public List<Servicos> findByNomeContainingIgnoreCase(String nome);
	public List<Servicos> findByDescricaoContainingIgnoreCase(String descricao);
	public List<Servicos> findByIdServico(Long idServico);
	
}

package SENAI.ipiranga.com.lavaRapido.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SENAI.ipiranga.com.lavaRapido.Repository.ServicosRepository;
import SENAI.ipiranga.com.lavaRapido.Model.Servicos;

@RestController
@RequestMapping("/servicos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ServicosController {

	@Autowired
	private ServicosRepository repository;
	
	@GetMapping
	public ResponseEntity<List<Servicos>> getAll(){
		return ResponseEntity.ok(repository.findAll());
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<List<Servicos>> buscarPorId(@PathVariable Long id) {
		return ResponseEntity.ok(repository.findByIdServico(id));
	}
	
	@GetMapping("/servicos/{servicos}")
	public ResponseEntity<List<Servicos>> getByServicos(@PathVariable String servicos){
		return ResponseEntity.ok(repository.findByDescricaoContainingIgnoreCase(servicos));
	}
	
	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Servicos>> getByNome(@PathVariable String nome){
		return ResponseEntity.ok(repository.findByNomeContainingIgnoreCase(nome));
	}
	
	@PostMapping
	public ResponseEntity<Servicos> post(@RequestBody Servicos servicos){
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(servicos));
	}
	
	@PutMapping
	public ResponseEntity<Servicos> put(@RequestBody Servicos servicos){
		return ResponseEntity.status(HttpStatus.OK).body(repository.save(servicos));
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable long id) {
		repository.deleteById(id);
	}
}
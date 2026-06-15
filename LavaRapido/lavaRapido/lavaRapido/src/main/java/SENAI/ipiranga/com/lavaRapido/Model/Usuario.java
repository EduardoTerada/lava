package SENAI.ipiranga.com.lavaRapido.Model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="usuarios")

public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idCliente; 
	private String nome;
	private String endereco;
	private String telefone;
	private String usuario;
	private String senha;
	



	@OneToMany(mappedBy= "usuarios" , cascade = CascadeType.REMOVE)
	@JsonIgnoreProperties("usuarios")
	private List<Veiculos>veiculos;




	public long getIdCliente() {
		return idCliente;
	}




	public void setIdCliente(long idCliente) {
		this.idCliente = idCliente;
	}




	public String getNome() {
		return nome;
	}




	public void setNome(String nome) {
		this.nome = nome;
	}




	public String getEndereco() {
		return endereco;
	}




	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}




	public String getTelefone() {
		return telefone;
	}




	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	
	public String getSenha() {
		return senha;
	}




	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	public String getUsuario() {
		return usuario;
	}




	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}


	public List<Veiculos> getVeiculos() {
		return veiculos;
	}




	public void setVeiculos(List<Veiculos> veiculos) {
		this.veiculos = veiculos;
	}

	
	

}

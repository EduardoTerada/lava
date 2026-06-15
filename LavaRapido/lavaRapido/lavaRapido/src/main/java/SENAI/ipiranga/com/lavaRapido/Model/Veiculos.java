package SENAI.ipiranga.com.lavaRapido.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="veiculo")

public class Veiculos {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long idVeiculo;
	private String usuarios;
	private String modelo;
	private String placa;
	private String cor;
	
	 
		@OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL)
		@JsonIgnoreProperties("servicos")
		private List<Servicos> servicos ;


		public long getIdVeiculo() {
			return idVeiculo;
		}


		public void setIdVeiculo(long idVeiculo) {
			this.idVeiculo = idVeiculo;
		}


		public String getUsuarios() {
			return usuarios;
		}


		public void setIUsuarios(String usuarios) {
			this.usuarios = usuarios;
		}


		public String getModelo() {
			return modelo;
		}


		public void setModelo(String modelo) {
			this.modelo = modelo;
		}


		public String getPlaca() {
			return placa;
		}


		public void setPlaca(String placa) {
			this.placa = placa;
		}


		public String getCor() {
			return cor;
		}


		public void setCor(String cor) {
			this.cor = cor;
		}


		public List<Servicos> getServicos() {
			return servicos;
		}


		public void setServicos(List<Servicos> servicos) {
			this.servicos = servicos;
		}

	
	

}

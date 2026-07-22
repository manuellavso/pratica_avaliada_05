package com.generation.infostore.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

//CRIAR ENTIDADE E NOMEAR TABELA
@Entity 
@Table(name = "tb_pedidos")
public class Pedido {
	
	//ATRIBUTOS E VALIDAÇÕES
	@Id //PRIMARY KEY
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	@NotBlank(message = "O atributo produto é obrigatório!")
	@Size(min = 2, max = 100, message = "O atributo produto deve ter no mínimo 2 e no máximo 100 caracteres.")
	@Column(length = 100)
	private String produto;
	
	@NotBlank(message = "O atributo descricao é obrigatório!")
	@Size(min = 5, max = 500, message = "O atributo descricao deve ter no mínimo 5 e no máximo 500 caracteres.")
	@Column(length = 500)
	private String descricao;
	
	@NotNull(message = "O atributo valor é obrigatório!")
	@DecimalMin(value = "0.01", message = "O valor deve ser maior que zero!")
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal valor;
	
	@UpdateTimestamp 
	private LocalDateTime data;
	
	//OBJETO DA CLASSE CLIENTE
	@ManyToOne //FOREIGN KEY
	@JsonIgnoreProperties("pedido") //PARA NÃO TER UM LOOP
	private Cliente cliente;

	
	//GETTERS AND SETTERS
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}

	
	public String getProduto() {
		return produto;
	}
	public void setProduto(String produto) {
		this.produto = produto;
	}

	
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	
	public BigDecimal getValor() {
		return valor;
	}
	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	
	public LocalDateTime getData() {
		return data;
	}
	public void setData(LocalDateTime data) {
		this.data = data;
	}

	
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
}

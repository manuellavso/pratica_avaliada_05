package com.generation.infostore.controller;

import java.util.List;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.generation.infostore.model.Pedido;
import com.generation.infostore.repository.ClienteRepository;
import com.generation.infostore.repository.PedidoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class PedidoController {
	
	@Autowired
	private PedidoRepository pedidoRepository;
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	
	//MÉTODO GET
	//1. LISTAR TUDO
	@GetMapping
	public ResponseEntity<List<Pedido>> getAll(){
		return ResponseEntity.ok(pedidoRepository.findAll());
				
		// SELECT * FROM tb_pedidos;
	}
	
	//2. CONSULTA POR ID
	@GetMapping("/{id}")
	public ResponseEntity<Pedido> getById(@PathVariable Long id){ 
		return pedidoRepository.findById(id) 
				.map(resposta  -> ResponseEntity.ok(resposta))
				.orElse(ResponseEntity.notFound().build()); 
			
		//SELECT * FROM tb_pedidos WHERE id = ?;
	}
			
	//3. PESQUISA POR PRODUTO
	@GetMapping("/produto/{produto}")
	public ResponseEntity<List<Pedido>> getAllByProduto(@PathVariable String produto){
		return ResponseEntity.ok(pedidoRepository.findAllByProdutoContainingIgnoreCase(produto));
			
		//SELECT + FROM tb_pedidos WHERE produto LIKE "%?%";
	}
	
	
	//MÉTODO POST
	//CADASTRO
	@PostMapping
	public ResponseEntity<Pedido> post(@Valid @RequestBody Pedido pedido){ 

		if (clienteRepository.existsById(pedido.getCliente().getId())){
			pedido.setId(null);
					
				return ResponseEntity.status(HttpStatus.CREATED).body(pedidoRepository.save(pedido));
			//INSERT INTO tb_pedidos(....) VALUES (?);
		}
				
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O cliente não existe!", null); //ERRO 400 BAD REQUEST
	}


	//MÉTODO PUT
	//ATUALIZAÇÃO
	@PutMapping
	public ResponseEntity<Pedido> put(@Valid @RequestBody Pedido pedido){ 
				
		if(pedidoRepository.existsById(pedido.getId())) {
					
			if (clienteRepository.existsById(pedido.getCliente().getId())){
				return ResponseEntity.ok(pedidoRepository.save(pedido));
				//UPDATE tb_pedidos SET produto = "?", descricao = "?" , valor = "?", cliente = "?"   WHERE id = ?;
			}
					
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O cliente não existe!", null); //ERRO 400 BAD REQUEST

		}	
				
		return ResponseEntity.notFound().build();
		
	}


	//MÉTODO DELETE
	//REMOVE PEDIDO PELO ID
	@ResponseStatus(HttpStatus.NO_CONTENT) //SE DER CERTO, RETORNA O NO_CONTENT (204)
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id){
				
		Optional<Pedido> pedido = pedidoRepository.findById(id);
				
		//SE NÃO ENCONTRAR O PEDIDO (id) RETORNA NOT FOUND
		if(pedido.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
				
		//SE ENCONTRAR, ELE DELETA
		pedidoRepository.deleteById(id);
					
		//DELETE * FROM tb_pedidos WHERE id = ?;
	}
	
}

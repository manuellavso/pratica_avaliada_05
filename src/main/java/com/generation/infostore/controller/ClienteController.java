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

import com.generation.infostore.model.Cliente;
import com.generation.infostore.repository.ClienteRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ClienteController {
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	//MÉTODOS GET
	//1. LISTAR TUDO
	@GetMapping
	public ResponseEntity<List<Cliente>> getAll(){
		return ResponseEntity.ok(clienteRepository.findAll());
				
		// SELECT * FROM tb_clientes;
	}
			
	//2. CONSULTA POR ID
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> getById(@PathVariable Long id){
		return clienteRepository.findById(id)
				.map(resposta  -> ResponseEntity.ok(resposta)) 
				.orElse(ResponseEntity.notFound().build()); 
				
		//SELECT * FROM tb_clientes WHERE id = ?;
	}
			
	//3. PESQUISA POR NOME
	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Cliente>> getAllByNome(@PathVariable String nome){
		return ResponseEntity.ok(clienteRepository.findAllByNomeContainingIgnoreCase(nome));
				
		//SELECT + FROM tb_clientes WHERE nome LIKE "%?%";
	}
	
	
	//MÉTODO POST
	//CADASTRAR NOVO CLIENTE
	@PostMapping
	public ResponseEntity<Cliente> post(@Valid @RequestBody Cliente cliente){ 
		return ResponseEntity.status(HttpStatus.CREATED).body(clienteRepository.save(cliente));
					
		//INSERT INTO tb_clientes(....) VALUES (?);
	}
			
		
	//MÉTODO PUT
	//ATUALIZAÇÃO
	@PutMapping
	public ResponseEntity<Cliente> put(@Valid @RequestBody Cliente cliente){ 
					
		if(clienteRepository.existsById(cliente.getId()))
			return ResponseEntity.ok(clienteRepository.save(cliente));
			
		//UPDATE tb_clientes SET nome = ? WHERE id = ?;
					
			return ResponseEntity.notFound().build();
	}
			
			
	//MÉTODO DELETE
	//REMOVE CLIENTE POR ID
	@ResponseStatus(HttpStatus.NO_CONTENT) //SE DER CERTO, RETORNA O NO_CONTENT (204)
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id){
					
		Optional<Cliente> categoria = clienteRepository.findById(id);
					
		if(categoria.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
					
		clienteRepository.deleteById(id);
						
		//DELETE * FROM tb_clientes WHERE id = ?;
	}

}

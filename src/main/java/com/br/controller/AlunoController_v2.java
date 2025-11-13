package com.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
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

import com.br.exception.ResourceNotFoundException;
import com.br.model.Aluno;
import com.br.repository.AlunoRepository;

@RequestMapping("/calunos/v2/")
@CrossOrigin(origins= "*")
@RestController
public class AlunoController_v2 {

	@Autowired
	private AlunoRepository alunoRep;
	
	
	//Listar todos os alunos
	//Metodo REST, utlizando-se do GET, no seguinte endereço-> http://localhost:8080/calunos/v2/aluno
	@GetMapping("/aluno")
	public List<Aluno> listarAlunos() {
			
		return this.alunoRep.findAll(Sort.by(Sort.Direction.ASC, "nome"));
		
	}
	
	//Consultar um único aluno
	//Metodo REST, utilizando-se do GET, no seguinte endereço-> http://localhost:8080/calunos/v2/aluno/<id>
	@GetMapping("/aluno/{id}")
	public ResponseEntity<Aluno> consultarAluno(@PathVariable Long id) {

		Aluno aluno = this.alunoRep.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado. ID: " + id));
				
		return ResponseEntity.ok(aluno);
		
	}
	
	//Inserir um aluno
	//Metodo REST, utilizando-se do POST, no seguinte endereço-> http://localhost:8080/calunos/v2/aluno	
	@PostMapping("/aluno/{key}")
	public Aluno inserir(@PathVariable String key, @RequestBody Aluno aluno) {
				
		if(!key.equalsIgnoreCase("123456")){
			//emitir uma exceção
			throw new IllegalArgumentException("Chave inválida!");
		}
		
		
		return this.alunoRep.save(aluno);
		
	}
	
	
	//Excluir um aluno
	//Metodo REST, utlizando-se do DELETE, no seguinte endereço -> http://localhost:8080/calunos/aluno/v2/<id>
	@DeleteMapping("/aluno/{id}")
	public void excluir(@PathVariable Long id) {
		
		if(!this.alunoRep.existsById(id)) {
			//emitir uma exceção
			throw new ResourceNotFoundException("Aluno não encontrado. ID: " + id);
		}
		
		//Se existir, exclui o aluno
		this.alunoRep.deleteById(id);
		
		
	}
	
	//Alterar um aluno
	//Metodo REST, utilizando-se do PUT, no seguinte endereço -> http://localhost:8080/calunos/v2/aluno/<id>, 
	//e ainda passando os novos valores pelo corpo do método
	@PutMapping("/aluno/{id}")
	public  ResponseEntity<Aluno> alterar(@PathVariable Long id, @RequestBody Aluno aluno_parametro){
		
		Aluno aluno = this.alunoRep.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado. ID: " + id));

		aluno.setId(aluno_parametro.getId());
		aluno.setNome(aluno_parametro.getNome());
		aluno.setMatricula(aluno_parametro.getMatricula());
		
		
		Aluno atualizado = this.alunoRep.save(aluno);
		
		return ResponseEntity.ok(atualizado);
		
		
	}
	
	
	
	
	
}

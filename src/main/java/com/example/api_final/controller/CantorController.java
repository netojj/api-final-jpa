package com.example.api_final.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api_final.entity.Cantor;
import com.example.api_final.service.CantorService;

@RestController
@RequestMapping("/api/cantores")
public class CantorController {
	
	@Autowired
	private CantorService cantorService;
	
	@GetMapping
	private ResponseEntity<List<Cantor>> listarTodos() {
		return ResponseEntity.ok(cantorService.listarTodos());
	}
	
	@GetMapping("/{id}")
	private ResponseEntity<Cantor> listarCantorById(@PathVariable Long id){
		Optional<Cantor> cantor = cantorService.buscarPorId(id);
		
		if (cantor.isPresent()) {
			return ResponseEntity.ok(cantor.get());
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping
	private Cantor criar(@RequestBody Cantor cantor){
		return cantorService.criar(cantor);
	}
	
    @PutMapping("/{id}")
    public ResponseEntity<Cantor> atualizar(@PathVariable Long id, @RequestBody Cantor cantorAtualizado) {
        Optional<Cantor> cantorAtual = cantorService.atualizar(id, cantorAtualizado);

        if (cantorAtual.isPresent()) {
            return ResponseEntity.ok(cantorAtual.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = cantorService.deletar(id);

        if (deletado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}

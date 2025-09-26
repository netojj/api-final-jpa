package com.example.api_final.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api_final.entity.Musica;
import com.example.api_final.service.MusicaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/musicas")
public class MusicaController {
	
	@Autowired
    private MusicaService musicaService;
	
    @GetMapping
    public List<Musica> listarTodos() {
        return musicaService.listarTodos();
    }

	@GetMapping("/{id}")
    public ResponseEntity<Musica> buscarPorId(@PathVariable Long id) {
        Optional<Musica> musica = musicaService.buscarPorId(id);

        if (musica.isPresent()) {
            return ResponseEntity.ok(musica.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Musica criar(@RequestBody Musica musica) {
        return musicaService.criar(musica);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Musica> atualizar(@PathVariable Long id, @RequestBody Musica musicaAtualizada) {
        Optional<Musica> musicaAtual = musicaService.atualizar(id, musicaAtualizada);

        if (musicaAtual.isPresent()) {
            return ResponseEntity.ok(musicaAtual.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = musicaService.deletar(id);

        if (deletado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}


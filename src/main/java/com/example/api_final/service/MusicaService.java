package com.example.api_final.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.api_final.entity.Cantor;
import com.example.api_final.entity.Musica;
import com.example.api_final.repository.CantorRepository;
import com.example.api_final.repository.MusicaRepository;
import java.util.List;
import java.util.Optional;

@Service
public class MusicaService {

	@Autowired
    private MusicaRepository musicaRepository;
	
	@Autowired
    private CantorRepository cantorRepository;


    public List<Musica> listarTodos() {
        return musicaRepository.findAll();
    }

    public Optional<Musica> buscarPorId(Long id) {
        return musicaRepository.findById(id);
    }
    
    public Musica criar(Musica musica) {
        if (musica.getCantor() == null || musica.getCantor().getId() == null) {
            throw new RuntimeException("É necessário informar o ID de um cantor existente.");
        }
        
        Optional<Cantor> cantorOptional = cantorRepository.findById(musica.getCantor().getId());

        if (!cantorOptional.isPresent()) {
            throw new RuntimeException("Cantor não encontrado.");
        }

	    musica.setCantor(cantorOptional.get());
	
	    return musicaRepository.save(musica);
    }

    public Optional<Musica> atualizar(Long id, Musica musicaAtualizada) {
        Optional<Musica> musicaOptional = musicaRepository.findById(id);

        if (musicaOptional.isPresent()) {
            Musica musica = musicaOptional.get();
            musica.setNome(musicaAtualizada.getNome());
            musica.setGenero(musicaAtualizada.getGenero());

            Musica salva = musicaRepository.save(musica);
            return Optional.of(salva);
        }

        return Optional.empty();
    }

    public boolean deletar(Long id) {
        if (musicaRepository.existsById(id)) {
            musicaRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
}


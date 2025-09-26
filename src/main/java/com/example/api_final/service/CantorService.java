package com.example.api_final.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.api_final.entity.Cantor;
import com.example.api_final.entity.Musica;
import com.example.api_final.repository.CantorRepository;
import com.example.api_final.repository.MusicaRepository;

@Service
public class CantorService {
	
	@Autowired
    private MusicaRepository musicaRepository;
	
	@Autowired
    private CantorRepository cantorRepository;


    public List<Cantor> listarTodos() {
        return cantorRepository.findAll();
    }

    public Optional<Cantor> buscarPorId(Long id) {
        return cantorRepository.findById(id);
    }

    public Cantor criar(Cantor cantor) {
        if (cantor.getMusicas() != null) {
            for (Musica musica : cantor.getMusicas()) {
                musica.setCantor(cantor);
            }
        }
        return cantorRepository.save(cantor);
    }
    
    public Optional<Cantor> atualizar(Long id, Cantor cantorAtualizado) {
    	Optional<Cantor> cantorOptional = cantorRepository.findById(id);
    	
    	if (cantorOptional.isPresent()) {
			Cantor cantor = cantorOptional.get();
			cantor.setNome(cantorAtualizado.getNome());
			
			List<Musica> musicasPersistidas = buscarOuCriarMusicas(cantorAtualizado.getMusicas());
			cantor.setMusicas(musicasPersistidas);
			
			Cantor cantorSalvo = cantorRepository.save(cantor);
			return Optional.of(cantorSalvo);
		}
    	return Optional.empty();
    }
    

    public boolean deletar(Long id) {
        if (cantorRepository.existsById(id)) {
        	cantorRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    private List<Musica> buscarOuCriarMusicas(List<Musica> musicas) {
        List<Musica> musicasPersistidas = new ArrayList();

        if (musicas == null || musicas.isEmpty()) {
            return musicasPersistidas;
        }

        for (Musica musica : musicas) {
            if (musica.getId() != null) {
                Optional<Musica> existente = musicaRepository.findById(musica.getId());
                if (existente.isPresent()) {
                    musicasPersistidas.add(existente.get());
                } else {
                    Musica nova = musicaRepository.save(musica);
                    musicasPersistidas.add(nova);
                }
            } else {
                Musica nova = musicaRepository.save(musica);
                musicasPersistidas.add(nova);
            }
        }
        return musicasPersistidas;
    }

}

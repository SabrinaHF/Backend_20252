package br.uniesp.si.techback.service;

import br.uniesp.si.techback.exception.EntidadeNaoEncontradaException;
import br.uniesp.si.techback.model.Favoritos;
import br.uniesp.si.techback.repository.FavoritosRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class FavoritosService {

    private final FavoritosRepository favoritosRepo;

    public FavoritosService(FavoritosRepository favoritosRepo) {
        this.favoritosRepo = favoritosRepo;
    }

    public List<Favoritos> listarPorUsuario(Long usuarioId) {
        return favoritosRepo.findByUsuarioId(usuarioId);
    }

    public Favoritos adicionar(Favoritos favorito) {
        return favoritosRepo.save(favorito);
    }

    public void remover(Long id) {
        favoritosRepo.deleteById(id);
    }
}
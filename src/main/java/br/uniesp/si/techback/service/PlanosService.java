package br.uniesp.si.techback.service;

import br.uniesp.si.techback.exception.EntidadeNaoEncontradaException;
import br.uniesp.si.techback.model.Planos;
import br.uniesp.si.techback.repository.PlanosRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class PlanosService {

    private final PlanosRepository planoRepo;

    public PlanosService(PlanosRepository planosRepo) {
        this.planosRepo = planosRepo;
    }

    public List<Planos> listarTodos() {
        return planosRepo.findAll();
    }

    public Optional<Planos> buscarPorId(Long id) {
        return planosRepo.findById(id);
    }

    public Planos criar(Planos planos) {
        return planosRepo.save(planos);
    }

    public Optional<Planos> atualizar(Long id, Planos planos) {
        return planosRepo.findById(id).map(p -> {
            p.setNome(planos.getNome());
            p.setPreco(planos.getPreco());
            return planosRepo.save(p);
        });
    }

    public boolean deletar(Long id) {
        if(planosRepo.existsById(id)) {
            planosRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
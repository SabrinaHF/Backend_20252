package br.uniesp.si.techback.service;

import br.uniesp.si.techback.exception.EntidadeNaoEncontradaException;
import br.uniesp.si.techback.model.Genero;
import br.uniesp.si.techback.repository.GeneroRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

@Service
public class GeneroService {

    private final GeneroRepository generoRepo;

    public GeneroService(GeneroRepository generoRepo) {
        this.generoRepo = generoRepo;
    }

    public List<Genero> listarTodos() {
        return generoRepo.findAll();
    }

    public Genero criar(Genero genero) {
        return generoRepo.save(genero);
    }
}
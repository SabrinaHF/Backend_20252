package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.model.Genero;
import br.uniesp.si.techback.service.GeneroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/genero")
public class GeneroController {

    private final GeneroRepository generoRepo;

    public GeneroController(GeneroRepository generoRepo) {
        this.generoRepo = generoRepo;
    }

    @GetMapping
    public List<Genero> listarGeneros() {
        return generoRepo.findAll();
    }

    @PostMapping
    public Genero criarGenero(@RequestBody Genero genero) {
        return generoRepo.save(genero);
    }
}

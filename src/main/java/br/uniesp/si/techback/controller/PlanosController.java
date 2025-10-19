package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.model.Planos;
import br.uniesp.si.techback.service.PlanosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/planos")
public class PlanoController {

    private final PlanoRepository planoRepo;

    public PlanoController(PlanoRepository planoRepo) {
        this.planoRepo = planoRepo;
    }

    @GetMapping
    public List<Plano> listarPlanos() {
        return planoRepo.findAll();
    }

    @PostMapping
    public Plano criarPlano(@RequestBody Plano plano) {
        return planoRepo.save(plano);
    }
}

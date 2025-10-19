package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.model.Enderecos;
import br.uniesp.si.techback.service.EnderecosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {

    private final EnderecoRepository enderecoRepo;

    public EnderecoController(EnderecoRepository enderecoRepo) {
        this.enderecoRepo = enderecoRepo;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Endereco> listarEnderecosDoUsuario(@PathVariable Long usuarioId) {
        return enderecoRepo.findByUsuarioId(usuarioId);
    }

    @PostMapping
    public Endereco criarEndereco(@RequestBody Endereco endereco) {
        return enderecoRepo.save(endereco);
    }
}

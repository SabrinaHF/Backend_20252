package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.model.Favoritos;
import br.uniesp.si.techback.service.FavoritosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/favoritos")
public class FavoritosController {

    private final FavoritoRepository favoritoRepo;

    public FavoritosController(FavoritoRepository favoritoRepo) {
        this.favoritoRepo = favoritoRepo;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Favorito> listarFavoritosDoUsuario(@PathVariable Long usuarioId) {
        return favoritoRepo.findByUsuarioId(usuarioId);
    }

    @PostMapping
    public Favorito adicionarFavorito(@RequestBody Favorito favorito) {
        return favoritoRepo.save(favorito);
    }

    @DeleteMapping("/{id}")
    public void removerFavorito(@PathVariable Long id) {
        favoritoRepo.deleteById(id);
    }
}

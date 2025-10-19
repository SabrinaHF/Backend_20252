package br.uniesp.si.techback.service;

import br.uniesp.si.techback.exception.EntidadeNaoEncontradaException;
import br.uniesp.si.techback.model.Enderecos;
import br.uniesp.si.techback.repository.EnderecosRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class EnderecosService {

    private final EnderecosRepository enderecosRepo;

    public EnderecosService(EnderecosRepository enderecosRepo) {
        this.enderecoRepo = enderecoRepo;
    }

    public List<Enderecos> listarPorUsuario(Long usuarioId) {
        return enderecosRepo.findByUsuarioId(usuarioId);
    }

    public Enderecos criar(Enderecos enderecos) {
        return enderecosRepo.save(enderecos);
    }

    public Enderecos atualizar(Long id, Enderecos enderecos) {
        return enderecosRepo.findById(id).map(e -> {
            e.setRua(enderecos.getRua());
            e.setCidade(enderecos.getCidade());
            e.setEstado(enderecos.getEstado());
            e.setCep(enderecos.getCep());
            return enderecosRepo.save(e);
        }).orElse(null);
    }

    public boolean deletar(Long id) {
        if(enderecosRepo.existsById(id)) {
            enderecosRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
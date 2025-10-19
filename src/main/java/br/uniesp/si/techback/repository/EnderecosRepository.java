package br.uniesp.si.techback.repository;

import br.uniesp.si.techback.model.Enderecos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecosRepository extends JpaRepository<Enderecos, Long> {
    List<Enderecos> findByUsuarioId(Long usuarioId);
}
package br.com.projeto.cvsapi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.projeto.cvsapi.model.AtaqueCibernetico;

@Repository
public interface AtaqueCiberneticoRepository
        extends JpaRepository<AtaqueCibernetico, Long> {

    List<AtaqueCibernetico> findByExcluidoFalse();

    Page<AtaqueCibernetico> findByExcluidoFalse(Pageable pageable);

    Optional<AtaqueCibernetico> findByIdAndExcluidoFalse(Long id);

    @Query("""
            SELECT a FROM AtaqueCibernetico a
            WHERE a.excluido = false
            AND (:tipoAtaque IS NULL OR a.attackType = :tipoAtaque)
            AND (:gravidade IS NULL OR a.severityLevel = :gravidade)
            AND (:protocolo IS NULL OR a.protocol = :protocolo)
            """)
    Page<AtaqueCibernetico> filtrarAtaques(
            @Param("tipoAtaque") String tipoAtaque,
            @Param("gravidade") String gravidade,
            @Param("protocolo") String protocolo,
            Pageable pageable
    );

    @Query("""
        SELECT a.attackType, COUNT(a)
        FROM AtaqueCibernetico a
        WHERE a.excluido = false
        GROUP BY a.attackType
        """)
    List<Object[]> contarPorTipoDeAtaque();
}

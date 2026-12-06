package br.com.projeto.cvsapi.controller;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.projeto.cvsapi.model.AtaqueCibernetico;
import br.com.projeto.cvsapi.service.AtaqueCiberneticoService;
import br.com.projeto.cvsapi.service.RelatorioAssincronoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ataques")
public class AtaqueCiberneticoController {

    private final AtaqueCiberneticoService service;
    private final RelatorioAssincronoService relatorioService;

    public AtaqueCiberneticoController(
            AtaqueCiberneticoService service,
            RelatorioAssincronoService relatorioService) {
        this.service = service;
        this.relatorioService = relatorioService;
    }

    @GetMapping
    public ResponseEntity<Page<AtaqueCibernetico>> listarPaginado(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanho) {

        Pageable pageable = PageRequest.of(
                pagina,
                tamanho,
                Sort.by("id").ascending()
        );

        return ResponseEntity.ok(service.listarPaginado(pageable));
    }

    @GetMapping("/filtrar")
    public ResponseEntity<Page<AtaqueCibernetico>> filtrarAtaques(
            @RequestParam(required = false) String tipoAtaque,
            @RequestParam(required = false) String gravidade,
            @RequestParam(required = false) String protocolo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanho) {

        Pageable pageable = PageRequest.of(
                pagina,
                tamanho,
                Sort.by("id").ascending()
        );

        Page<AtaqueCibernetico> resultado = service.filtrarAtaques(
                tipoAtaque,
                gravidade,
                protocolo,
                pageable
        );

        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/estatisticas/tipos")
    public ResponseEntity<Map<String, Long>> estatisticasPorTipoDeAtaque() {
        return ResponseEntity.ok(service.estatisticasPorTipoDeAtaque());
    }

    @GetMapping("/relatorio/assinc")
    public CompletableFuture<ResponseEntity<Map<String, Long>>> gerarRelatorioAssincrono() {

        return relatorioService.gerarRelatorio()
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtaqueCibernetico> buscarPorId(
            @PathVariable Long id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AtaqueCibernetico> cadastrar(
            @Valid @RequestBody AtaqueCibernetico ataque) {

        AtaqueCibernetico novoAtaque = service.salvar(ataque);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoAtaque);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtaqueCibernetico> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AtaqueCibernetico ataque) {

        return service.atualizar(id, ataque)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        boolean excluido = service.excluirLogicamente(id);

        if (excluido) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}

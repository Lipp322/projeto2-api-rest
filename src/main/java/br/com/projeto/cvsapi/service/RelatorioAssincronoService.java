package br.com.projeto.cvsapi.service;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class RelatorioAssincronoService {

    private final AtaqueCiberneticoService ataqueService;

    public RelatorioAssincronoService(
            AtaqueCiberneticoService ataqueService) {
        this.ataqueService = ataqueService;
    }

    @Async
    public CompletableFuture<Map<String, Long>> gerarRelatorio() {

        Map<String, Long> estatisticas =
                ataqueService.estatisticasPorTipoDeAtaque();

        return CompletableFuture.completedFuture(estatisticas);
    }
}

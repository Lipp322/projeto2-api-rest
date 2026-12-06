package br.com.projeto.cvsapi.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import br.com.projeto.cvsapi.model.AtaqueCibernetico;
import br.com.projeto.cvsapi.repository.AtaqueCiberneticoRepository;


@Service
public class AtaqueCiberneticoService {

    private final AtaqueCiberneticoRepository repository;

    public AtaqueCiberneticoService(AtaqueCiberneticoRepository repository) {
        this.repository = repository;
    }

    public List<AtaqueCibernetico> listarTodos() {
        return repository.findByExcluidoFalse();
    }

    public Page<AtaqueCibernetico> listarPaginado(Pageable pageable) {
        return repository.findByExcluidoFalse(pageable);
    }

    public Page<AtaqueCibernetico> filtrarAtaques(
            String tipoAtaque,
            String gravidade,
            String protocolo,
            Pageable pageable) {

        return repository.filtrarAtaques(
                tipoAtaque,
                gravidade,
                protocolo,
                pageable
        );
    }

    public Optional<AtaqueCibernetico> buscarPorId(Long id) {
        return repository.findByIdAndExcluidoFalse(id);
    }

    public AtaqueCibernetico salvar(AtaqueCibernetico ataque) {
        ataque.setId(null);
        ataque.setExcluido(false);

        return repository.save(ataque);
    }

    public Optional<AtaqueCibernetico> atualizar(
            Long id, AtaqueCibernetico dadosAtualizados) {

        return repository.findByIdAndExcluidoFalse(id)
                .map(ataqueExistente -> {

                    dadosAtualizados.setId(id);
                    dadosAtualizados.setExcluido(false);

                    dadosAtualizados.setHashRegistro(
                            ataqueExistente.getHashRegistro()
                    );

                    return repository.save(
                            copiarDados(ataqueExistente, dadosAtualizados)
                    );
                });
    }

    public boolean excluirLogicamente(Long id) {
        return repository.findByIdAndExcluidoFalse(id)
                .map(ataque -> {
                    ataque.setExcluido(true);
                    repository.save(ataque);
                    return true;
                })
                .orElse(false);
    }

    public Map<String, Long> estatisticasPorTipoDeAtaque() {

    List<Object[]> resultados = repository.contarPorTipoDeAtaque();

    Map<String, Long> estatisticas = new LinkedHashMap<>();

    for (Object[] resultado : resultados) {

        String tipoAtaque = (String) resultado[0];
        Long quantidade = (Long) resultado[1];

        estatisticas.put(tipoAtaque, quantidade);
    }

    return estatisticas;
}

    private AtaqueCibernetico copiarDados(
            AtaqueCibernetico original,
            AtaqueCibernetico atualizado) {

        original.setTimestamp(atualizado.getTimestamp());
        original.setSourceIpAddress(atualizado.getSourceIpAddress());
        original.setDestinationIpAddress(atualizado.getDestinationIpAddress());
        original.setSourcePort(atualizado.getSourcePort());
        original.setDestinationPort(atualizado.getDestinationPort());
        original.setProtocol(atualizado.getProtocol());
        original.setPacketLength(atualizado.getPacketLength());
        original.setPacketType(atualizado.getPacketType());
        original.setTrafficType(atualizado.getTrafficType());
        original.setPayloadData(atualizado.getPayloadData());
        original.setMalwareIndicators(atualizado.getMalwareIndicators());
        original.setAnomalyScore(atualizado.getAnomalyScore());
        original.setAlertsWarnings(atualizado.getAlertsWarnings());
        original.setAttackType(atualizado.getAttackType());
        original.setAttackSignature(atualizado.getAttackSignature());
        original.setActionTaken(atualizado.getActionTaken());
        original.setSeverityLevel(atualizado.getSeverityLevel());
        original.setUserInformation(atualizado.getUserInformation());
        original.setDeviceInformation(atualizado.getDeviceInformation());
        original.setNetworkSegment(atualizado.getNetworkSegment());
        original.setGeoLocationData(atualizado.getGeoLocationData());
        original.setProxyInformation(atualizado.getProxyInformation());
        original.setFirewallLogs(atualizado.getFirewallLogs());
        original.setIdsIpsAlerts(atualizado.getIdsIpsAlerts());
        original.setLogSource(atualizado.getLogSource());

        return original;
    }
}

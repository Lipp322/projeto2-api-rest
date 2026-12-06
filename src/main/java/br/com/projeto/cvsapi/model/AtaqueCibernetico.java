package br.com.projeto.cvsapi.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "ataques_ciberneticos")
public class AtaqueCibernetico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "data_hora")
    private LocalDateTime timestamp;

    @NotBlank
    @Size(max = 45)
    @Column(name = "ip_origem")
    private String sourceIpAddress;

    @NotBlank
    @Size(max = 45)
    @Column(name = "ip_destino")
    private String destinationIpAddress;

    @NotNull
    @Column(name = "porta_origem")
    private Integer sourcePort;

    @NotNull
    @Column(name = "porta_destino")
    private Integer destinationPort;

    @NotBlank
    @Size(max = 10)
    @Column(name = "protocolo")
    private String protocol;

    @NotNull
    @Column(name = "tamanho_pacote")
    private Integer packetLength;

    @NotBlank
    @Size(max = 20)
    @Column(name = "tipo_pacote")
    private String packetType;

    @NotBlank
    @Size(max = 20)
    @Column(name = "tipo_trafego")
    private String trafficType;

    @NotBlank
    @Size(max = 255)
    @Column(name = "dados_payload")
    private String payloadData;

    @Size(max = 50)
    @Column(name = "indicadores_malware")
    private String malwareIndicators;

    @NotNull
    @Digits(integer = 3, fraction = 2)
    @Column(name = "pontuacao_anomalia")
    private BigDecimal anomalyScore;

    @Size(max = 50)
    @Column(name = "alertas_avisos")
    private String alertsWarnings;

    @NotBlank
    @Size(max = 30)
    @Column(name = "tipo_ataque")
    private String attackType;

    @NotBlank
    @Size(max = 50)
    @Column(name = "assinatura_ataque")
    private String attackSignature;

    @NotBlank
    @Size(max = 20)
    @Column(name = "acao_tomada")
    private String actionTaken;

    @NotBlank
    @Size(max = 20)
    @Column(name = "nivel_gravidade")
    private String severityLevel;

    @NotBlank
    @Size(max = 100)
    @Column(name = "informacoes_usuario")
    private String userInformation;

    @NotBlank
    @Size(max = 255)
    @Column(name = "informacoes_dispositivo")
    private String deviceInformation;

    @NotBlank
    @Size(max = 20)
    @Column(name = "segmento_rede")
    private String networkSegment;

    @NotBlank
    @Size(max = 100)
    @Column(name = "dados_geolocalizacao")
    private String geoLocationData;

    @Size(max = 45)
    @Column(name = "informacoes_proxy")
    private String proxyInformation;

    @Size(max = 50)
    @Column(name = "logs_firewall")
    private String firewallLogs;

    @Size(max = 50)
    @Column(name = "alertas_ids_ips")
    private String idsIpsAlerts;

    @NotBlank
    @Size(max = 20)
    @Column(name = "origem_log")
    private String logSource;

    @NotBlank
    @Size(max = 64)
    @Column(name = "hash_registro")
    private String hashRegistro;

    @Column(name = "excluido", nullable = false)
    private Boolean excluido;

    public AtaqueCibernetico() {
    }

    public Long getId() { return id; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getSourceIpAddress() { return sourceIpAddress; }
    public String getDestinationIpAddress() { return destinationIpAddress; }
    public Integer getSourcePort() { return sourcePort; }
    public Integer getDestinationPort() { return destinationPort; }
    public String getProtocol() { return protocol; }
    public Integer getPacketLength() { return packetLength; }
    public String getPacketType() { return packetType; }
    public String getTrafficType() { return trafficType; }
    public String getPayloadData() { return payloadData; }
    public String getMalwareIndicators() { return malwareIndicators; }
    public BigDecimal getAnomalyScore() { return anomalyScore; }
    public String getAlertsWarnings() { return alertsWarnings; }
    public String getAttackType() { return attackType; }
    public String getAttackSignature() { return attackSignature; }
    public String getActionTaken() { return actionTaken; }
    public String getSeverityLevel() { return severityLevel; }
    public String getUserInformation() { return userInformation; }
    public String getDeviceInformation() { return deviceInformation; }
    public String getNetworkSegment() { return networkSegment; }
    public String getGeoLocationData() { return geoLocationData; }
    public String getProxyInformation() { return proxyInformation; }
    public String getFirewallLogs() { return firewallLogs; }
    public String getIdsIpsAlerts() { return idsIpsAlerts; }
    public String getLogSource() { return logSource; }
    public String getHashRegistro() { return hashRegistro; }
    public Boolean getExcluido() { return excluido; }

    public void setId(Long id) { this.id = id; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setSourceIpAddress(String sourceIpAddress) { this.sourceIpAddress = sourceIpAddress; }
    public void setDestinationIpAddress(String destinationIpAddress) { this.destinationIpAddress = destinationIpAddress; }
    public void setSourcePort(Integer sourcePort) { this.sourcePort = sourcePort; }
    public void setDestinationPort(Integer destinationPort) { this.destinationPort = destinationPort; }
    public void setProtocol(String protocol) { this.protocol = protocol; }
    public void setPacketLength(Integer packetLength) { this.packetLength = packetLength; }
    public void setPacketType(String packetType) { this.packetType = packetType; }
    public void setTrafficType(String trafficType) { this.trafficType = trafficType; }
    public void setPayloadData(String payloadData) { this.payloadData = payloadData; }
    public void setMalwareIndicators(String malwareIndicators) { this.malwareIndicators = malwareIndicators; }
    public void setAnomalyScore(BigDecimal anomalyScore) { this.anomalyScore = anomalyScore; }
    public void setAlertsWarnings(String alertsWarnings) { this.alertsWarnings = alertsWarnings; }
    public void setAttackType(String attackType) { this.attackType = attackType; }
    public void setAttackSignature(String attackSignature) { this.attackSignature = attackSignature; }
    public void setActionTaken(String actionTaken) { this.actionTaken = actionTaken; }
    public void setSeverityLevel(String severityLevel) { this.severityLevel = severityLevel; }
    public void setUserInformation(String userInformation) { this.userInformation = userInformation; }
    public void setDeviceInformation(String deviceInformation) { this.deviceInformation = deviceInformation; }
    public void setNetworkSegment(String networkSegment) { this.networkSegment = networkSegment; }
    public void setGeoLocationData(String geoLocationData) { this.geoLocationData = geoLocationData; }
    public void setProxyInformation(String proxyInformation) { this.proxyInformation = proxyInformation; }
    public void setFirewallLogs(String firewallLogs) { this.firewallLogs = firewallLogs; }
    public void setIdsIpsAlerts(String idsIpsAlerts) { this.idsIpsAlerts = idsIpsAlerts; }
    public void setLogSource(String logSource) { this.logSource = logSource; }
    public void setHashRegistro(String hashRegistro) { this.hashRegistro = hashRegistro; }
    public void setExcluido(Boolean excluido) { this.excluido = excluido; }
}

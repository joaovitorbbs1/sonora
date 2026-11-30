package br.edu.ifpe.sonora.dto;

import java.util.List;
import java.util.Map;

public record DashboardResponseDTO(
        long totalUsuarios,
        long totalArtistas,
        long totalAlbuns,
        long totalEdicoes,
        long totalFaixas,
        long totalColecoesPublicas,
        long totalColecoesPrivadas,
        Map<String, Long> albunsPorGenero,
        List<ColecaoResponseDTO> topColecoes,
        List<AlbumResponseDTO> ultimosAlbunsCadastrados
) {}
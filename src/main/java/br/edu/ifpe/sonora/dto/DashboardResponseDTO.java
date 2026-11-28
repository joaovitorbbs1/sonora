package br.edu.ifpe.sonora.dto;

import br.edu.ifpe.sonora.model.Genero;
import java.util.Map;

public record DashboardResponseDTO(
        long totalUsuarios,
        long totalArtistas,
        long totalAlbuns,
        long totalEdicoes,
        long totalColecoesPublicas,
        Map<Genero, Long> albunsPorGenero
) {}
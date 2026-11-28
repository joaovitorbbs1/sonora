package br.edu.ifpe.sonora.service;

import br.edu.ifpe.sonora.model.Genero;
import br.edu.ifpe.sonora.model.Visibilidade;
import br.edu.ifpe.sonora.dto.DashboardResponseDTO;
import br.edu.ifpe.sonora.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.Map;

@Service
public class DashboardService {

    private final AlbumRepository albumRepository;
    private final ArtistaRepository artistaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ColecaoRepository colecaoRepository;
    private final EdicaoRepository edicaoRepository;

    public DashboardService(AlbumRepository albumRepository,
                            ArtistaRepository artistaRepository,
                            UsuarioRepository usuarioRepository,
                            ColecaoRepository colecaoRepository,
                            EdicaoRepository edicaoRepository) {
        this.albumRepository = albumRepository;
        this.artistaRepository = artistaRepository;
        this.usuarioRepository = usuarioRepository;
        this.colecaoRepository = colecaoRepository;
        this.edicaoRepository = edicaoRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponseDTO obterEstatisticasGerais() {
        long totalUsuarios = usuarioRepository.count();
        long totalArtistas = artistaRepository.count();
        long totalAlbuns = albumRepository.count();
        long totalEdicoes = edicaoRepository.count();
        long totalColecoesPublicas = colecaoRepository.countByVisibilidade(Visibilidade.PUBLICA);

        // Monta um mapa automático com a contagem de álbuns para CADA gênero do Enum Genero
        Map<Genero, Long> albunsPorGenero = new EnumMap<>(Genero.class);
        for (Genero genero : Genero.values()) {
            albunsPorGenero.put(genero, albumRepository.countByGenero(genero));
        }

        return new DashboardResponseDTO(
                totalUsuarios,
                totalArtistas,
                totalAlbuns,
                totalEdicoes,
                totalColecoesPublicas,
                albunsPorGenero
        );
    }
}
package br.edu.ifpe.sonora.service;

import br.edu.ifpe.sonora.dto.AlbumResponseDTO;
import br.edu.ifpe.sonora.dto.ColecaoResponseDTO;
import br.edu.ifpe.sonora.dto.DashboardResponseDTO;
import br.edu.ifpe.sonora.model.Genero;
import br.edu.ifpe.sonora.model.Visibilidade;
import br.edu.ifpe.sonora.repository.*;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final AlbumRepository albumRepository;
    private final ArtistaRepository artistaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ColecaoRepository colecaoRepository;
    private final EdicaoRepository edicaoRepository;
    private final FaixaRepository faixaRepository;

    public DashboardService(AlbumRepository albumRepository,
                            ArtistaRepository artistaRepository,
                            UsuarioRepository usuarioRepository,
                            ColecaoRepository colecaoRepository,
                            EdicaoRepository edicaoRepository,
                            FaixaRepository faixaRepository) {
        this.albumRepository = albumRepository;
        this.artistaRepository = artistaRepository;
        this.usuarioRepository = usuarioRepository;
        this.colecaoRepository = colecaoRepository;
        this.edicaoRepository = edicaoRepository;
        this.faixaRepository = faixaRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponseDTO obterDadosGerais() {
        long totalUsuarios = usuarioRepository.count();
        long totalArtistas = artistaRepository.count();
        long totalAlbuns = albumRepository.count();
        long totalEdicoes = edicaoRepository.count();
        long totalFaixas = faixaRepository.count();
        long colecoesPublicas = colecaoRepository.countByVisibilidade(Visibilidade.PUBLICA);
        long colecoesPrivadas = colecaoRepository.countByVisibilidade(Visibilidade.PRIVADA);

        // Inclui apenas gêneros que possuem pelo menos 1 álbum cadastrado, usando a descrição formatada
        Map<String, Long> albunsPorGenero = new LinkedHashMap<>();
        for (Genero g : Genero.values()) {
            long qtd = albumRepository.countByGenero(g);
            if (qtd > 0) {
                albunsPorGenero.put(g.getDescricao(), qtd);
            }
        }

        List<ColecaoResponseDTO> topColecoes = colecaoRepository.findTopColecoesComMaisAlbuns()
                .stream()
                .limit(5)
                .map(ColecaoResponseDTO::new)
                .toList();

        List<AlbumResponseDTO> ultimosAlbuns = albumRepository
                .findAll(PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "id")))
                .stream()
                .map(AlbumResponseDTO::new)
                .toList();

        return new DashboardResponseDTO(
                totalUsuarios,
                totalArtistas,
                totalAlbuns,
                totalEdicoes,
                totalFaixas,
                colecoesPublicas,
                colecoesPrivadas,
                albunsPorGenero,
                topColecoes,
                ultimosAlbuns
        );
    }
}
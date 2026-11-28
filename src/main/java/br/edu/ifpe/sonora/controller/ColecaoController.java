package br.edu.ifpe.sonora.controller;

import br.edu.ifpe.sonora.dto.ColecaoAlbumRequestDTO;
import br.edu.ifpe.sonora.dto.ColecaoAlbumResponseDTO;
import br.edu.ifpe.sonora.dto.ColecaoRequestDTO;
import br.edu.ifpe.sonora.dto.ColecaoResponseDTO;
import br.edu.ifpe.sonora.service.ColecaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colecoes")
public class ColecaoController {

    private final ColecaoService colecaoService;

    public ColecaoController(ColecaoService colecaoService) {
        this.colecaoService = colecaoService;
    }

    @PostMapping
    public ResponseEntity<ColecaoResponseDTO> criarColecao(@RequestBody @Valid ColecaoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(colecaoService.criarColecao(dto));
    }

    @PostMapping("/albuns")
    public ResponseEntity<ColecaoAlbumResponseDTO> adicionarAlbum(@RequestBody @Valid ColecaoAlbumRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(colecaoService.adicionarAlbum(dto));
    }

    @DeleteMapping("/{colecaoId}/albuns/{albumId}")
    public ResponseEntity<Void> removerAlbum(
            @PathVariable Long colecaoId,
            @PathVariable Long albumId) {
        colecaoService.removerAlbum(colecaoId, albumId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ColecaoResponseDTO>> listarMinhasColecoes(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(colecaoService.listarColecoesDoProprioUsuario(usuarioId));
    }

    @GetMapping("/usuario/{usuarioId}/publicas")
    public ResponseEntity<List<ColecaoResponseDTO>> listarColecoesPublicas(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(colecaoService.listarColecoesPublicasDoUsuario(usuarioId));
    }

    @GetMapping("/{colecaoId}/albuns")
    public ResponseEntity<List<ColecaoAlbumResponseDTO>> listarAlbunsDaColecao(@PathVariable Long colecaoId) {
        return ResponseEntity.ok(colecaoService.listarAlbunsDaColecao(colecaoId));
    }
}
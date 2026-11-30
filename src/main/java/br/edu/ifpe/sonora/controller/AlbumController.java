package br.edu.ifpe.sonora.controller;

import br.edu.ifpe.sonora.dto.AlbumRequestDTO;
import br.edu.ifpe.sonora.dto.AlbumResponseDTO;
import br.edu.ifpe.sonora.model.Genero;
import br.edu.ifpe.sonora.service.AlbumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/albuns")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping
    public ResponseEntity<AlbumResponseDTO> cadastrar(@RequestBody @Valid AlbumRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(albumService.cadastrar(dto));
    }

    @GetMapping("/genero/{genero}")
    public ResponseEntity<List<AlbumResponseDTO>> buscarPorGenero(@PathVariable Genero genero) {
        return ResponseEntity.ok(albumService.buscarPorGenero(genero));
    }

    @GetMapping
    public ResponseEntity<List<AlbumResponseDTO>> listarTodos() {
        return ResponseEntity.ok(albumService.listarTodos());
    }

    @GetMapping("/generos")
    public ResponseEntity<List<Map< String, String>>> listarGeneros() {
        var generos = Arrays.stream(Genero.values())
                .map(g -> Map.of("codigo", g.name(), "descricao", g.getDescricao()))
                .toList();
        return ResponseEntity.ok(generos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDuplicidade(
            @PathVariable Long id,
            @RequestParam Long adminId) {
        albumService.deletarDuplicidade(id, adminId);
        return ResponseEntity.noContent().build();
    }
}
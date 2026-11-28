package br.edu.ifpe.sonora.controller;

import br.edu.ifpe.sonora.dto.ArtistaResponseDTO;
import br.edu.ifpe.sonora.dto.BandaRequestDTO;
import br.edu.ifpe.sonora.dto.SoloRequestDTO;
import br.edu.ifpe.sonora.model.Status;
import br.edu.ifpe.sonora.service.ArtistaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    @PostMapping("/solo")
    public ResponseEntity<ArtistaResponseDTO> cadastrarSolo(@RequestBody @Valid SoloRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(artistaService.cadastrarSolo(dto));
    }

    @PostMapping("/banda")
    public ResponseEntity<ArtistaResponseDTO> cadastrarBanda(@RequestBody @Valid BandaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(artistaService.cadastrarBanda(dto));
    }

    @GetMapping
    public ResponseEntity<List<ArtistaResponseDTO>> listar(@RequestParam(required = false) String nome) {
        if (nome != null && !nome.isBlank()) {
            return ResponseEntity.ok(artistaService.buscarPorNome(nome));
        }
        return ResponseEntity.ok(artistaService.listarTodos());
    }

    @PatchMapping("/banda/{id}/status")
    public ResponseEntity<ArtistaResponseDTO> atualizarStatusBanda(
            @PathVariable Long id,
            @RequestParam Status status) {
        return ResponseEntity.ok(artistaService.atualizarStatusBanda(id, status));
    }
}
package br.edu.ifpe.sonora.controller;

import br.edu.ifpe.sonora.dto.EdicaoRequestDTO;
import br.edu.ifpe.sonora.dto.EdicaoResponseDTO;
import br.edu.ifpe.sonora.service.EdicaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/edicoes")
public class EdicaoController {

    private final EdicaoService edicaoService;

    public EdicaoController(EdicaoService edicaoService) {
        this.edicaoService = edicaoService;
    }

    @PostMapping
    public ResponseEntity<EdicaoResponseDTO> cadastrar(@RequestBody @Valid EdicaoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(edicaoService.cadastrar(dto));
    }

    @GetMapping("/album/{albumId}")
    public ResponseEntity<List<EdicaoResponseDTO>> listarPorAlbum(@PathVariable Long albumId) {
        return ResponseEntity.ok(edicaoService.listarPorAlbum(albumId));
    }
}
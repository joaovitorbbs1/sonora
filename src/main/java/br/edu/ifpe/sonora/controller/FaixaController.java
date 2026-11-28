package br.edu.ifpe.sonora.controller;

import br.edu.ifpe.sonora.dto.FaixaRequestDTO;
import br.edu.ifpe.sonora.dto.FaixaResponseDTO;
import br.edu.ifpe.sonora.service.FaixaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/faixas")
public class FaixaController {

    private final FaixaService faixaService;

    public FaixaController(FaixaService faixaService) {
        this.faixaService = faixaService;
    }

    @PostMapping
    public ResponseEntity<FaixaResponseDTO> cadastrar(@RequestBody @Valid FaixaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(faixaService.cadastrar(dto));
    }

    @GetMapping("/album/{albumId}/edicao/{numeroEdicao}")
    public ResponseEntity<List<FaixaResponseDTO>> listarTracklist(
            @PathVariable Long albumId,
            @PathVariable Long numeroEdicao) {
        return ResponseEntity.ok(faixaService.listarTracklist(albumId, numeroEdicao));
    }

    @GetMapping("/album/{albumId}/edicao/{numeroEdicao}/duracao-total")
    public ResponseEntity<Map < String, Integer>> obterDuracaoTotal(
            @PathVariable Long albumId,
            @PathVariable Long numeroEdicao) {
        int totalSegundos = faixaService.obterDuracaoTotalEmSegundos(albumId, numeroEdicao);
        return ResponseEntity.ok(Map.of("duracaoTotalSegundos", totalSegundos));
    }
}
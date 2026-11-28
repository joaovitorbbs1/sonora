package br.edu.ifpe.sonora.controller;

import br.edu.ifpe.sonora.dto.DashboardResponseDTO;
import br.edu.ifpe.sonora.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public ResponseEntity<DashboardResponseDTO> obterEstatisticas() {
        return ResponseEntity.ok(dashboardService.obterEstatisticasGerais());
    }
}
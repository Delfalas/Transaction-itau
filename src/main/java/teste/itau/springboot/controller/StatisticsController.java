package teste.itau.springboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import teste.itau.springboot.dto.StatisticsResponse;
import teste.itau.springboot.service.TransacaoService;

import java.util.DoubleSummaryStatistics;

@RequestMapping("/estatistica")
@RestController
public class StatisticsController {

    private TransacaoService transacaoService;

    public StatisticsController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public ResponseEntity<StatisticsResponse> getStatistics(){
        DoubleSummaryStatistics statistics = transacaoService.getStatistics();
        return ResponseEntity.ok(new StatisticsResponse(statistics));
    }

}

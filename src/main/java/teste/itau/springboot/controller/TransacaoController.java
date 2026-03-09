package teste.itau.springboot.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import teste.itau.springboot.dto.TransacaoRequest;
import teste.itau.springboot.model.Transacao;
import teste.itau.springboot.service.TransacaoService;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public ResponseEntity<Void>createTransacao(@Valid @RequestBody TransacaoRequest request){
        if (request.getDataHora().isAfter(OffsetDateTime.now()) || request.getValor() <= 0){
            return ResponseEntity.unprocessableEntity().build();
        }
        transacaoService.addTransacao(new Transacao(request.getValor(),request.getDataHora()));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteTransacao(){
        transacaoService.clearTransacoes();
        return ResponseEntity.ok().build();
    }

}

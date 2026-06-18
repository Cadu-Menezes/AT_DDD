package br.com.streamer.atddd.infra.api;

import br.com.streamer.atddd.dominio.comum.ViolacaoDeNegocioException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ViolacaoDeNegocioException.class)
    public ResponseEntity<Map<String, Object>> tratarViolacaoDeNegocio(ViolacaoDeNegocioException ex) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("codigoViolacao", ex.getCodigoViolacao());
        resposta.put("mensagem", ex.getMessage());

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(resposta);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, Object>> tratarEntidadeNaoEncontrada(EntityNotFoundException ex) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("mensagem", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarValidacaoBean(MethodArgumentNotValidException ex) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("mensagem", "Dados de entrada invalidos");

        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(erroCampo -> {
            erros.put(erroCampo.getField(), erroCampo.getDefaultMessage());
        });

        resposta.put("erros", erros);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resposta);
    }
}

package br.com.infofix.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.*;
@RestControllerAdvice
public class ApiErros {
    @ExceptionHandler(ResponseStatusException.class) public ResponseEntity<Map<String,String>> negocio(ResponseStatusException e){return ResponseEntity.status(e.getStatusCode()).body(Map.of("mensagem",Objects.toString(e.getReason(),"Operação inválida.")));}
    @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,String>> validacao(MethodArgumentNotValidException e){String campos=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()).distinct().reduce((a,b)->a+", "+b).orElse("dados");return ResponseEntity.badRequest().body(Map.of("mensagem","Verifique os campos: "+campos));}
    @ExceptionHandler({MethodArgumentTypeMismatchException.class,HttpMessageNotReadableException.class}) public ResponseEntity<Map<String,String>> formato(){return ResponseEntity.badRequest().body(Map.of("mensagem","Formato de dados inválido."));}
    @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,String>> conflito(){return ResponseEntity.status(409).body(Map.of("mensagem","Registro duplicado ou conflito de integridade."));}
}

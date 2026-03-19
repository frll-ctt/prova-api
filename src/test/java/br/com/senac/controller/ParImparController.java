package br.com.senac.controller;

import br.com.senac.dtos.ParImparDtos;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/Prova")
@CrossOrigin
public class ParImparController {

    @GetMapping("/validarNumero")
    @ResponseBody
    public ResponseEntity<ParImparDtos> validarNumero(@RequestParam int numero) {

        int resto = numero % 2;
        String resultado;

        if (resto == 0) {
            resultado = "Par";
        } else {
            resultado = "Ímpar";
        }

        ParImparDtos response = new ParImparDtos(resto, resultado);

        return ResponseEntity.ok(response);
    }
}
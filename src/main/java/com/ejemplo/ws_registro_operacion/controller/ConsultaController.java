package com.ejemplo.ws_registro_operacion.controller;

import com.ejemplo.ws_registro_operacion.dto.ConsultaRequest;
import com.ejemplo.ws_registro_operacion.dto.ConsultaResponse;
import com.ejemplo.ws_registro_operacion.service.BinaryLookupService;
import com.ejemplo.ws_registro_operacion.util.TablasReferenciasException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
@RequestMapping("/api/consulta")
public class ConsultaController {
    private final BinaryLookupService service;

    public ConsultaController(BinaryLookupService service) {
        this.service = service;
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<ConsultaResponse> consultar(@Validated @RequestBody ConsultaRequest request)
            throws IOException, TablasReferenciasException {
        ConsultaResponse resp = service.buscar(request.getNumeroRegistro());
        return ResponseEntity.ok(resp);
    }

}
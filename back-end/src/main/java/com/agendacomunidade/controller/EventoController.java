package com.agendacomunidade.controller;

import com.agendacomunidade.model.Evento;
import com.agendacomunidade.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping("/eventos")
    public List<Evento> listarEventos() {
        return eventoService.listarEventos();
    }

    @PostMapping("/eventos")
    public ResponseEntity<Evento> cadastrarEvento(@Valid @RequestBody Evento evento) {
        Evento novoEvento = eventoService.cadastrarEvento(evento);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoEvento);
    }

    @GetMapping("/eventos/{id}")
    public ResponseEntity<Evento> buscarEventoPorId(@PathVariable Long id) {
        Evento evento = eventoService.buscarEventoPorId(id);

        if (evento == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(evento);
    }

    @DeleteMapping("/eventos/{id}")
    public ResponseEntity<Void> excluirEvento(@PathVariable Long id) {
        boolean excluido = eventoService.excluirEvento(id);

        if (!excluido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/eventos/{id}")
    public ResponseEntity<Evento> editarEvento(
            @PathVariable Long id,
            @Valid @RequestBody Evento novosDados) {

        Evento evento = eventoService.editarEvento(id, novosDados);

        if (evento == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(evento);
    }
}


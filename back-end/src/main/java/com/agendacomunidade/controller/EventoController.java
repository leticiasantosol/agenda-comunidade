package com.agendacomunidade.controller;

import com.agendacomunidade.model.Evento;
import com.agendacomunidade.service.EventoService;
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
    public Evento cadastrarEvento(@RequestBody Evento evento) {
        return eventoService.cadastrarEvento(evento);
    }

    @GetMapping("/eventos/{id}")
    public Evento buscarEventoPorId(@PathVariable Long id) {
        return eventoService.buscarEventoPorId(id);
    }

    @DeleteMapping("/eventos/{id}")
    public boolean excluirEvento(@PathVariable Long id) {
        return eventoService.excluirEvento(id);
    }

    @PutMapping("/eventos/{id}")
    public Evento editarEvento(@PathVariable Long id, @RequestBody Evento novosDados) {
        return eventoService.editarEvento(id, novosDados);
    }
}


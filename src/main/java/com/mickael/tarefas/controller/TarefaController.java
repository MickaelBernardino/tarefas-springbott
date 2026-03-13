package com.mickael.tarefas.controller;

import com.mickael.tarefas.model.Tarefa;
import com.mickael.tarefas.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping("/tarefas")
    public String listar(@RequestParam(required = false) String filtro, Model model) {

        List<Tarefa> tarefas;

        if ("pendentes".equals(filtro)) {
            tarefas = tarefaService.listarPendentes();
        } else if ("concluidas".equals(filtro)) {
            tarefas = tarefaService.listarConcluidas();
        } else {
            tarefas = tarefaService.listarTodas();
        }

        int total = tarefaService.listarTodas().size();
        int pendentes = tarefaService.listarPendentes().size();
        int concluidas = tarefaService.listarConcluidas().size();

        model.addAttribute("tarefas", tarefas);
        model.addAttribute("total", total);
        model.addAttribute("pendentes", pendentes);
        model.addAttribute("concluidas", concluidas);
        model.addAttribute("filtroAtual", filtro);

        return "lista";
    }
}
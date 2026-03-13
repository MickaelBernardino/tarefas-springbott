package com.mickael.tarefas.service;

import com.mickael.tarefas.model.Tarefa;
import com.mickael.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public List<Tarefa> listarPendentes() {
        return tarefaRepository.findByConcluidaFalse();
    }

    public List<Tarefa> listarConcluidas() {
        return tarefaRepository.findByConcluidaTrue();
    }

}
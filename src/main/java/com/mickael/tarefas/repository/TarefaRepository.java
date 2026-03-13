package com.mickael.tarefas.repository;
import com.mickael.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import  java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{
    List<Tarefa> findByConcluidaFalse();
    List<Tarefa> findByConcluidaTrue();

}

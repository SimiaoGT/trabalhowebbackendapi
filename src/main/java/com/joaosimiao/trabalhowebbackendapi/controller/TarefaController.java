package com.joaosimiao.trabalhowebbackendapi.controller;

import com.joaosimiao.trabalhowebbackendapi.model.Tarefa;
import com.joaosimiao.trabalhowebbackendapi.repository.TarefaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas") // todos os endpoints começam com /tarefas
public class TarefaController {

    private final TarefaRepository repository;

    // Injeção de dependência via construtor
    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // CREATE (POST) - criar uma nova tarefa
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // READ (GET) - listar todas as tarefas
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return repository.findAll();
    }

    // READ (GET) - buscar uma tarefa pelo ID
    @GetMapping("/{id}")
    public Optional<Tarefa> buscarPorId(@PathVariable Long id) {
        return repository.findById(id);
    }

    // UPDATE (PUT) - atualizar uma tarefa existente
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa dados) {
        return repository.findById(id)
                .map(t -> {
                    t.setNome(dados.getNome());
                    t.setDataEntrega(dados.getDataEntrega());
                    t.setResponsavel(dados.getResponsavel());
                    return repository.save(t);
                })
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));
    }

    // DELETE - remover uma tarefa
    @DeleteMapping("/{id}")
    public void removerTarefa(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

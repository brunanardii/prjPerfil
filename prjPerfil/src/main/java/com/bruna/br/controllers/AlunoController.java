package com.bruna.br.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bruna.br.entity.Aluno;
import com.bruna.br.service.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    @Autowired
    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping("/salvar")
    public Aluno salvarAluno(@RequestBody Aluno aluno) {
        return alunoService.saveAluno(aluno);
    }

    @DeleteMapping("/deletar/{idAluno}")
    public void deletarAluno(@PathVariable Long idAluno) {
        alunoService.deleteAluno(idAluno);
    }

    @GetMapping("/{idAluno}")
    public Aluno encontrarAluno(@PathVariable Long idAluno) {
        return alunoService.getAlunoById(idAluno);
    }

    @GetMapping
    public List<Aluno> listarAlunos() {
        return alunoService.getAllAlunos();
    }

    @PutMapping("/atualizar/{idAluno}")
    public Aluno atualizarAluno(@PathVariable Long idAluno, @RequestBody Aluno aluno) {
        aluno.setId(idAluno);
        return alunoService.saveAluno(aluno);
    }
}
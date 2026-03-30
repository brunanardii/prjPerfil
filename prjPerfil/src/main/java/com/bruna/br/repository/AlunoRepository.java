package com.bruna.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bruna.br.entity.Aluno;

public interface AlunoRepository extends JpaRepository <Aluno, Long>{
	

}

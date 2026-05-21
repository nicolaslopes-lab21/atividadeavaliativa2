package com.example.atividadeavaliativa2.repository;

import com.example.atividadeavaliativa2.model.FuncionarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<FuncionarioModel, Long> {
    Optional<FuncionarioModel> findbyEmail(String email);
}

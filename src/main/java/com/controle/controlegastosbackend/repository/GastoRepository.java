package com.controle.controlegastosbackend.repository;

import com.controle.controlegastosbackend.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GastoRepository extends JpaRepository<Gasto, Long> { }
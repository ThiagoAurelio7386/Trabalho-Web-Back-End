package com.example.Baozimvc.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Baozimvc.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
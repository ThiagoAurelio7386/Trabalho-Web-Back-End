package com.example.Baozimvc.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Baozimvc.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}

package com.davidpadaria.padaria.infrastructure.Repository;

import com.davidpadaria.padaria.infrastructure.Entitys.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto , Long> {
}
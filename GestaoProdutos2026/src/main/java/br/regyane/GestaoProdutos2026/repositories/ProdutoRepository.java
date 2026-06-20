package br.regyane.GestaoProdutos2026.repositories;

import br.regyane.GestaoProdutos2026.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
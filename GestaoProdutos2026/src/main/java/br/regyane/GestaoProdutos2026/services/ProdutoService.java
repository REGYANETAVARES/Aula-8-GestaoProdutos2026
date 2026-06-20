package br.regyane.GestaoProdutos2026.services;

import br.regyane.GestaoProdutos2026.exceptions.ResourceNotFoundException;
import br.regyane.GestaoProdutos2026.model.Produto;
import br.regyane.GestaoProdutos2026.repositories.ProdutoRepository;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private Logger logger = Logger.getLogger(ProdutoService.class.getName());

    @Autowired
    ProdutoRepository repository;

    public Produto buscarPorId(Long id) {
        logger.info("Procurando produto pelo ID!!!");
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Não há registros para esse ID"));
    }

    public List<Produto> buscarTodos() {
        logger.info("Buscando lista de produtos");
        return repository.findAll();
    }

    public Produto criar(Produto produto) {
        logger.info("Criando novo produto na base de dados");
        return repository.save(produto);
    }

    public Produto atualizar(Produto produto) {
        logger.info("Atualizando produto na base de dados");
        var entity = repository.findById(produto.getId()).orElseThrow(
            () -> new ResourceNotFoundException("Não há registros para esse ID"));
        entity.setNome(produto.getNome());
        entity.setDescricao(produto.getDescricao());
        entity.setPreco(produto.getPreco());
        entity.setQuantidade(produto.getQuantidade());
        entity.setPeso(produto.getPeso());
        entity.setTamanho(produto.getTamanho());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Removendo produto na base de dados, ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Não há registros para esse ID"));
        repository.delete(entity);
    }
}
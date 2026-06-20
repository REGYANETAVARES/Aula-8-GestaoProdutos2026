package br.regyane.GestaoProdutos2026.controller;

import br.regyane.GestaoProdutos2026.exceptions.RequisicaoInvalidaException;
import br.regyane.GestaoProdutos2026.model.Produto;
import br.regyane.GestaoProdutos2026.services.ProdutoService;
import br.regyane.GestaoProdutos2026.services.ValidaIdService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Produto buscarPorId(@PathVariable(value = "id") String id) throws Exception {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID não é válido");
        }
        Long idBD = valida.convertToLong(id);
        return service.buscarPorId(idBD);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Produto> buscarTodos() {
        return service.buscarTodos();
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Produto criar(@RequestBody Produto produto) {
        return service.criar(produto);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Produto atualizar(@RequestBody Produto produto) {
        return service.atualizar(produto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deletar(@PathVariable(value = "id") String id) throws Exception {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID não é válido");
        }
        Long idBD = valida.convertToLong(id);
        service.deletar(idBD);
        return ResponseEntity.noContent().build();
    }
}
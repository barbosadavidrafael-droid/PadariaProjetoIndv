package com.davidpadaria.padaria.Business;

import com.davidpadaria.padaria.infrastructure.Entitys.Produto;
import com.davidpadaria.padaria.infrastructure.Repository.ProdutoRepository;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public void salvarProduto(Produto produto){
produtoRepository.save(produto);
    }
    public Produto buscarPorId(Long id){
        return produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("item de padaria não encontrado" + id));

    }
    public List<Produto> listarTodos(){return produtoRepository.findAll();}

    public void atualizarProduto(Long id,Produto novoproduto){
        Produto existente = produtoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Item de padaria não encontrado com id" + id));
        existente.setNome(novoproduto.getNome());
        existente.setPreco(novoproduto.getPreco());
        existente.setQuantidade(novoproduto.getQuantidade());
        produtoRepository.save(existente);

    }
public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
}
}

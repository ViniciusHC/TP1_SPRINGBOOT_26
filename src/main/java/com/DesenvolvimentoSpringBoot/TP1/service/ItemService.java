package com.DesenvolvimentoSpringBoot.TP1.service;
import com.DesenvolvimentoSpringBoot.TP1.dto.ItemDTO;
import org.springframework.stereotype.Service;
import com.DesenvolvimentoSpringBoot.TP1.repository.ItemRepository;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public List<ItemDTO> listar(){
        return repository.buscarTodosItens();
    }

    public ItemDTO buscarItem(Long id){
        ItemDTO item = repository.buscarItemID(id);
        if (item == null) {
            System.out.println("Aviso: Item com ID " + id + " não encontrado.");
        }
        return item;
    }

    public String adicionarItem(ItemDTO novoItem){
        repository.adicionarItem(novoItem);
        return "Item adicionado com sucesso";
    }

    public String alterarItem(Long id, ItemDTO itemAlterado){
        repository.alterarITem(id, itemAlterado);
        return "Item alterado com sucesso";
    }

    public String removerItem(Long id){
        repository.removerItem(id);
        return "Item removido com sucesso";
    }
}

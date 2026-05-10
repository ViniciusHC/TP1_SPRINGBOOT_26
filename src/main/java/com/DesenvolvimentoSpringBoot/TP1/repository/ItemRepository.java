package com.DesenvolvimentoSpringBoot.TP1.repository;
import com.DesenvolvimentoSpringBoot.TP1.dto.ItemDTO;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Repository
public class ItemRepository {
    public List<ItemDTO> itens = new ArrayList<>();

    public ItemRepository() {
        itens.add(new ItemDTO(1L, "Coca cola", 10.99, "Bebida"));
        itens.add(new ItemDTO(2L,"Chocolate", 1.99, "Doce"));
        itens.add(new ItemDTO(3L,"Pizza", 20.00, "Comida"));
        itens.add(new ItemDTO(4L,"Água", 1.99, "Bebida"));
        itens.add(new ItemDTO(5L,"Banana", 0.99, "Fruta"));
    }

    public List<ItemDTO> buscarTodosItens(){
        System.out.println("Buscando no banco os produtos...");
        return itens;
    }

    public ItemDTO buscarItemID(Long id){
        ItemDTO itemEncontrado = itens.stream().filter(item -> Objects.equals(id, item.getId())).findFirst().orElse(null);
        return itemEncontrado;
    }

    public void adicionarItem(ItemDTO novoITem){
        itens.add(novoITem);
    }

    public void alterarITem(Long id, ItemDTO itemAlterado){
        ItemDTO itemEncontrado = itens.stream().filter(item -> Objects.equals(id, item.getId()))
                .findFirst().map(item -> {
                    item.setNome(itemAlterado.getNome());
                    item.setPreco(itemAlterado.getPreco());
                    item.setCategoria(itemAlterado.getCategoria());
                    return item;
                })
                .orElse(null);
    }

    public void removerItem(Long id){
        itens = itens.stream().filter(item -> !Objects.equals(item.getId(), id)).collect(Collectors.toList());
    }
}

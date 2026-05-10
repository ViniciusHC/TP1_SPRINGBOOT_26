package com.DesenvolvimentoSpringBoot.TP1.controllers;
import com.DesenvolvimentoSpringBoot.TP1.dto.ItemDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.DesenvolvimentoSpringBoot.TP1.service.ItemService;

import java.util.List;

@RestController
@RequestMapping("/itens")
public class ItemController {

    public ItemService service;

    public ItemController(ItemService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Object> listarItems() {
        List<ItemDTO> itens = service.listar();
        return ResponseEntity.ok(itens);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> buscarItem(@PathVariable Long id) {
        ItemDTO item = service.buscarItem(id);
        return ResponseEntity.ok(item);
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Object> adicionarItem(@RequestBody ItemDTO novoItem) {
        String resultado = service.adicionarItem(novoItem);
        return ResponseEntity.ok(resultado);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Object> adicionarItem(@PathVariable Long id, @RequestBody ItemDTO itemAlterado) {
        String resultado = service.alterarItem(id, itemAlterado);
        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/remover/{id}")
    public ResponseEntity<Object> removerITem(@PathVariable Long id) {
        String resultado = service.removerItem(id);
        return ResponseEntity.ok(resultado);
    }

}

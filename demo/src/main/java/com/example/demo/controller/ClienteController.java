package com.example.demo.controller;


import com.example.demo.DTO.ClienteDTO;
import com.example.demo.Entity.Cliente;
import com.example.demo.Service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cliente")
public class ClienteController {
    @Autowired
    private ClienteService ClienteService;

    @GetMapping
    private List<ClienteDTO> buscarClientes(){
        return ClienteService.findAllClientes();
    }
    @GetMapping("/{id}")
    private ResponseEntity<ClienteDTO> buscarAlunoPorId(@PathVariable Long id){
        return ClienteService.findClienteById(id)
                .map(cliente -> new ResponseEntity<>(cliente, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping
    private ClienteDTO criarCliente(@RequestBody Cliente cliente){
        return ClienteService.saveCliente(cliente);
    }
    @DeleteMapping("/{id}")
    private ResponseEntity<Void> excluirCliente(@PathVariable Long id){
        ClienteService.deleteCliente(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/{id}")
    private ClienteDTO atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente){
        return ClienteService.updateCliente(id, cliente);
    }
}

package com.deliverytech.delivery_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliverytech.delivery_api.dto.ClienteRequest;
import com.deliverytech.delivery_api.dto.ClienteResponse;
import com.deliverytech.delivery_api.service.ClienteService;

import jakarta.validation.Valid;

/*
Definimos através da annotation de que esse arquivo trabalha com
requisições HTTP/HTTPS
*/
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ClienteResponse criarCliente(@Valid @RequestBody ClienteRequest request) {
        return clienteService.criarCliente(request);
    }

    @GetMapping()
    public List<ClienteResponse> listarTodosClientes() {
        return clienteService.listarTodos();
    }

    @GetMapping("{id}")
    public ClienteResponse buscarCliente(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ClienteResponse atualizarCliente(@PathVariable Long id,
            @Valid @RequestBody ClienteRequest clienteAtualizado) {
        return clienteService.atualizarCliente(id, clienteAtualizado);
    }
}
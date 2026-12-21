package com.deliverytech.delivery_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverytech.delivery_api.dto.ClienteRequest;
import com.deliverytech.delivery_api.dto.ClienteResponse;
import com.deliverytech.delivery_api.model.Cliente;
import com.deliverytech.delivery_api.repository.ClienteRepository;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteResponse criarCliente(ClienteRequest request) {
        // Implementação do método para criar um cliente
        if (clienteRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Cliente já cadastrado");
        } else {
            Cliente cliente = new Cliente();

            cliente.setNome(request.nome());
            cliente.setEmail(request.email());
            cliente.setTelefone(request.telefone());
            cliente.setEndereco(request.endereco());
            cliente.setAtivo(true);

            cliente = clienteRepository.save(cliente);
            return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(), cliente.getTelefone(),
                    cliente.getEndereco(), cliente.isAtivo());
        }
    }

    public List<ClienteResponse> listarTodos() {
        return clienteRepository.findAll().stream().map(cliente -> new ClienteResponse(cliente.getId(),
                cliente.getNome(), cliente.getEmail(), cliente.getTelefone(), cliente.getEndereco(), cliente.isAtivo()))
                .toList();
    }
}
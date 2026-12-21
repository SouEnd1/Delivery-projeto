package com.deliverytech.delivery_api.dto;

public record ClienteRequest(
    String nome,
    String email,
    String telefone,
    String endereco
) {
}


//return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(), cliente.getTelefone(), cliente.getEndereco(), cliente.isAtivo());
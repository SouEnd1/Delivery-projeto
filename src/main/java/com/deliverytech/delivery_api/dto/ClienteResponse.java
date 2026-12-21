package com.deliverytech.delivery_api.dto;

public record ClienteResponse(
    Long id,
    String nome,
    String email,
    String telefone,
    String endereco,
    boolean ativo
) {
    
}

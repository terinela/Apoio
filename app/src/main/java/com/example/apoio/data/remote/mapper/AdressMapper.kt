package com.example.apoio.data.remote.mapper

import com.example.apoio.model.Address
import com.example.apoio.model.AddressResponse

fun AddressResponse.toDomain(): Address {
    return Address(
        id = ddd,
        titulo = complemento,
        descricao = logradouro,
        cep = cep,
        cidade = localidade,
        estado = uf
    )
}
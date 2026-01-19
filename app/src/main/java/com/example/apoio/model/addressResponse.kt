package com.example.apoio.model

import com.google.gson.annotations.SerializedName

data class AddressResponse(
    @SerializedName("cep")
    val cep: String?,

    @SerializedName("logradouro")
    val logradouro: String?,

    @SerializedName("complemento")
    val complemento: String?,

    @SerializedName("bairro")
    val bairro: String?,

    @SerializedName("localidade")
    val localidade: String?,

    @SerializedName("uf")
    val uf: String?,

    @SerializedName("ddd")
    val ddd: String?
)
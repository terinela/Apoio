package com.example.apoio.model


data class Address(
    val id: String?,
    val titulo: String?,
    val descricao: String?,
    val cep: String?,
    val cidade: String?,
    val estado: String?
)

/*fun listaTarefasExemplo(): List<TarefaUI> {
    return listOf(
        TarefaUI("Limpeza do bairro", "Zona Sul", "18/09/2026"),
        TarefaUI("Doação de alimentos", "Centro", "20/09/2026"),
        TarefaUI("Plantio de árvores", "Parque Verde", "22/09/2026")
    )
}*/

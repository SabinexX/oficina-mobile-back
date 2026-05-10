package com.oficina.oficina.entity

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import java.util.UUID

@Entity
@Table(name = "clientes")
data class Cliente(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @field:NotBlank(message = "O nome é obrigatório")
    var nome: String = "",

    var telefone: String = "",

    var cpf: String = ""
)
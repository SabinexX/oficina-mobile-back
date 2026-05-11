package com.oficina.oficina.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.util.UUID

@Entity
@Table(name = "pecas_servico")
data class PecaServico(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    var nome: String = "",

    var custo: Double = 0.0,

    var tipoAcrescimo: String = "",

    var acrescimo: Double = 0.0,

    var valorVenda: Double = 0.0,

    var lucro: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "servico_id")
    @JsonIgnore
    var servico: Servico? = null
)
package com.oficina.oficina.entity

import jakarta.persistence.*
import java.util.UUID

@Entity
@Table(name = "veiculos")
data class Veiculo(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    var placa: String = "",

    var modelo: String = "",

    var marca: String = "",

    var ano: Int? = null,

    var motor: String = "",

    var quilometragem: Int? = null,

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    var cliente: Cliente? = null
)
package com.oficina.oficina.entity

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "agendamentos")
data class Agendamento(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    var descricao: String = "",

    var dataHora: LocalDateTime = LocalDateTime.now(),

    @Enumerated(EnumType.STRING)
    var status: StatusAgendamento = StatusAgendamento.AGENDADO,

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    var cliente: Cliente? = null,

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    var veiculo: Veiculo? = null
)
package com.oficina.oficina.entity

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "servicos")
data class Servico(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    var descricao: String = "",

    var observacao: String = "",

    var valor: Double = 0.0,

    var dataEntrada: LocalDateTime = LocalDateTime.now(),

    @Enumerated(EnumType.STRING)
    var status: StatusServico = StatusServico.ORCAMENTO_PENDENTE,

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    var cliente: Cliente? = null,

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    var veiculo: Veiculo? = null,

    @OneToMany(
        mappedBy = "servico",
        cascade = [CascadeType.ALL],
        orphanRemoval = true
    )
    var pecas: MutableList<PecaServico> = mutableListOf()
)
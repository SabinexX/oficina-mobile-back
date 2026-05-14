package com.oficina.oficina.repository

import com.oficina.oficina.entity.Agendamento
import com.oficina.oficina.entity.StatusAgendamento
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface AgendamentoRepository : JpaRepository<Agendamento, UUID> {

    fun findByStatusOrderByDataHoraAsc(
        status: StatusAgendamento
    ): List<Agendamento>
}
package com.oficina.oficina.repository

import com.oficina.oficina.entity.Servico
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ServicoRepository : JpaRepository<Servico, UUID>
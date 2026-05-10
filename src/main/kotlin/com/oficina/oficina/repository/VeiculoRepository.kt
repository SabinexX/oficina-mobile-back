package com.oficina.oficina.repository

import com.oficina.oficina.entity.Veiculo
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface VeiculoRepository : JpaRepository<Veiculo, UUID>
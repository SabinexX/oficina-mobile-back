package com.oficina.oficina.repository

import com.oficina.oficina.entity.Cliente
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ClienteRepository : JpaRepository<Cliente, UUID>
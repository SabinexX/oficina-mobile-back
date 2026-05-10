package com.oficina.oficina.controller

import com.oficina.oficina.entity.Cliente
import com.oficina.oficina.repository.ClienteRepository
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = ["*"])
class ClienteController(
    private val clienteRepository: ClienteRepository
) {

    @GetMapping
    fun listar(): List<Cliente> {
        return clienteRepository.findAll()
    }

    @PostMapping
    fun cadastrar(@RequestBody @Valid cliente: Cliente): Cliente {
        return clienteRepository.save(cliente)
    }

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: UUID): ResponseEntity<Cliente> {

        val cliente = clienteRepository.findById(id)

        return if (cliente.isPresent) {
            ResponseEntity.ok(cliente.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: UUID,
        @RequestBody clienteAtualizado: Cliente
    ): ResponseEntity<Cliente> {

        val clienteOptional = clienteRepository.findById(id)

        if (clienteOptional.isEmpty) {
            return ResponseEntity.notFound().build()
        }

        val clienteExistente = clienteOptional.get()

        clienteExistente.nome = clienteAtualizado.nome
        clienteExistente.telefone = clienteAtualizado.telefone
        clienteExistente.cpf = clienteAtualizado.cpf

        val clienteSalvo = clienteRepository.save(clienteExistente)

        return ResponseEntity.ok(clienteSalvo)
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: UUID): ResponseEntity<Void> {

        if (!clienteRepository.existsById(id)) {
            return ResponseEntity.notFound().build()
        }

        clienteRepository.deleteById(id)

        return ResponseEntity.noContent().build()
    }
}
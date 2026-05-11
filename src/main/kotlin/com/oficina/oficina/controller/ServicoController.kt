package com.oficina.oficina.controller

import com.oficina.oficina.entity.Servico
import com.oficina.oficina.entity.StatusServico
import com.oficina.oficina.repository.ServicoRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/servicos")
@CrossOrigin(origins = ["*"])
class ServicoController(
    private val servicoRepository: ServicoRepository
) {

    @GetMapping
    fun listar(): List<Servico> {
        return servicoRepository.findAll()
    }

    @PostMapping
    fun cadastrar(@RequestBody servico: Servico): Servico {
        servico.status = StatusServico.ORCAMENTO_PENDENTE

        servico.pecas.forEach { peca ->
            peca.servico = servico
        }

        return servicoRepository.save(servico)
    }

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: UUID): ResponseEntity<Servico> {
        val servico = servicoRepository.findById(id)

        return if (servico.isPresent) {
            ResponseEntity.ok(servico.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: UUID,
        @RequestBody servicoAtualizado: Servico
    ): ResponseEntity<Servico> {

        val servicoOptional = servicoRepository.findById(id)

        if (servicoOptional.isEmpty) {
            return ResponseEntity.notFound().build()
        }

        val servicoExistente = servicoOptional.get()

        servicoExistente.descricao = servicoAtualizado.descricao
        servicoExistente.observacao = servicoAtualizado.observacao
        servicoExistente.valor = servicoAtualizado.valor
        servicoExistente.cliente = servicoAtualizado.cliente
        servicoExistente.veiculo = servicoAtualizado.veiculo

        servicoExistente.pecas.clear()

        servicoAtualizado.pecas.forEach { peca ->
            peca.servico = servicoExistente
            servicoExistente.pecas.add(peca)
        }

        val servicoSalvo = servicoRepository.save(servicoExistente)

        return ResponseEntity.ok(servicoSalvo)
    }

    @PutMapping("/{id}/status")
    fun atualizarStatus(
        @PathVariable id: UUID,
        @RequestParam status: StatusServico
    ): ResponseEntity<Servico> {

        val servicoOptional = servicoRepository.findById(id)

        if (servicoOptional.isEmpty) {
            return ResponseEntity.notFound().build()
        }

        val servico = servicoOptional.get()
        servico.status = status

        val servicoSalvo = servicoRepository.save(servico)

        return ResponseEntity.ok(servicoSalvo)
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: UUID): ResponseEntity<Void> {

        if (!servicoRepository.existsById(id)) {
            return ResponseEntity.notFound().build()
        }

        servicoRepository.deleteById(id)

        return ResponseEntity.noContent().build()
    }
}
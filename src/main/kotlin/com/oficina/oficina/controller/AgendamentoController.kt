package com.oficina.oficina.controller

import com.oficina.oficina.entity.Agendamento
import com.oficina.oficina.entity.StatusAgendamento
import com.oficina.oficina.repository.AgendamentoRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/agendamentos")
@CrossOrigin(origins = ["*"])
class AgendamentoController(
    private val agendamentoRepository: AgendamentoRepository
) {
    @GetMapping("/teste")
    fun teste(): String {
        return "Agendamento controller funcionando"
    }

    @GetMapping
    fun listar(): List<Agendamento> {
        return agendamentoRepository.findAll()
    }

    @GetMapping("/proximos")
    fun listarProximos(): List<Agendamento> {
        return agendamentoRepository.findByStatusOrderByDataHoraAsc(
            StatusAgendamento.AGENDADO
        )
    }

    @PostMapping
    fun cadastrar(@RequestBody agendamento: Agendamento): Agendamento {
        agendamento.status = StatusAgendamento.AGENDADO
        return agendamentoRepository.save(agendamento)
    }

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: UUID,
        @RequestBody agendamentoAtualizado: Agendamento
    ): ResponseEntity<Agendamento> {

        val agendamentoOptional = agendamentoRepository.findById(id)

        if (agendamentoOptional.isEmpty) {
            return ResponseEntity.notFound().build()
        }

        val agendamentoExistente = agendamentoOptional.get()

        agendamentoExistente.descricao = agendamentoAtualizado.descricao
        agendamentoExistente.dataHora = agendamentoAtualizado.dataHora
        agendamentoExistente.cliente = agendamentoAtualizado.cliente
        agendamentoExistente.veiculo = agendamentoAtualizado.veiculo

        val agendamentoSalvo = agendamentoRepository.save(agendamentoExistente)

        return ResponseEntity.ok(agendamentoSalvo)
    }

    @PutMapping("/{id}/status")
    fun atualizarStatus(
        @PathVariable id: UUID,
        @RequestParam status: StatusAgendamento
    ): ResponseEntity<Agendamento> {

        val agendamentoOptional = agendamentoRepository.findById(id)

        if (agendamentoOptional.isEmpty) {
            return ResponseEntity.notFound().build()
        }

        val agendamento = agendamentoOptional.get()
        agendamento.status = status

        val agendamentoSalvo = agendamentoRepository.save(agendamento)

        return ResponseEntity.ok(agendamentoSalvo)
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: UUID): ResponseEntity<Void> {

        if (!agendamentoRepository.existsById(id)) {
            return ResponseEntity.notFound().build()
        }

        agendamentoRepository.deleteById(id)

        return ResponseEntity.noContent().build()
    }
}
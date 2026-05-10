package com.oficina.oficina.controller

import com.oficina.oficina.entity.Veiculo
import com.oficina.oficina.repository.VeiculoRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/veiculos")
@CrossOrigin(origins = ["*"])
class VeiculoController(
    private val veiculoRepository: VeiculoRepository
) {

    @GetMapping
    fun listar(): List<Veiculo> {
        return veiculoRepository.findAll()
    }

    @PostMapping
    fun cadastrar(@RequestBody veiculo: Veiculo): Veiculo {
        return veiculoRepository.save(veiculo)
    }

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: UUID): ResponseEntity<Veiculo> {

        val veiculo = veiculoRepository.findById(id)

        return if (veiculo.isPresent) {
            ResponseEntity.ok(veiculo.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: UUID): ResponseEntity<Void> {

        if (!veiculoRepository.existsById(id)) {
            return ResponseEntity.notFound().build()
        }

        veiculoRepository.deleteById(id)

        return ResponseEntity.noContent().build()
    }
}
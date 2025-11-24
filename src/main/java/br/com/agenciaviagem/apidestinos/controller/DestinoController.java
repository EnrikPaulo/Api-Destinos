package br.com.agenciaviagem.apidestinos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.agenciaviagem.apidestinos.model.Destino;
import br.com.agenciaviagem.apidestinos.service.DestinoService;

@RestController
@RequestMapping("/destinos")
public class DestinoController {

    @Autowired
    private DestinoService servico;

    // LISTAR TODOS
    @GetMapping
    public List<Destino> listar() {
        return servico.listarTodos();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Destino> buscarPorId(@PathVariable Long id) {
        return servico.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CADASTRAR NOVO DESTINO
    @PostMapping
    public Destino cadastrar(@RequestBody Destino destino) {
        return servico.cadastrar(destino);
    }

    // ATUALIZAR DESTINO
    @PutMapping("/{id}")
    public ResponseEntity<Destino> atualizar(@PathVariable Long id, @RequestBody Destino destino) {
        Destino atualizado = servico.atualizar(id, destino);

        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }

    // DELETAR DESTINO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        boolean excluido = servico.excluir(id);
        if (excluido) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // AVALIAR DESTINO
    @PostMapping("/{id}/avaliar")
    public ResponseEntity<Destino> avaliar(@PathVariable Long id, @RequestParam int nota) {

        Destino destino = servico.avaliarDestino(id, nota);

        if (destino == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(destino);
    }
}
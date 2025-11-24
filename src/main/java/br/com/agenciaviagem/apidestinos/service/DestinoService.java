package br.com.agenciaviagem.apidestinos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.agenciaviagem.apidestinos.model.Destino;
import br.com.agenciaviagem.apidestinos.repositories.DestinoRepository;

@Service
public class DestinoService {

    @Autowired
    private DestinoRepository destinoRepository;

    // LISTAR TODOS
    public List<Destino> listarTodos() {
        return destinoRepository.findAll();
    }

    // BUSCAR POR ID
    public Optional<Destino> buscarPorId(Long id) {
        return destinoRepository.findById(id);
    }

    // CADASTRAR NOVO DESTINO
    public Destino cadastrar(Destino destino) {
        return destinoRepository.save(destino);
    }

    // ATUALIZAR DESTINO
    public Destino atualizar(Long id, Destino dados) {
        return destinoRepository.findById(id)
                .map(destino -> {
                    destino.setNome(dados.getNome());
                    destino.setLocalizacao(dados.getLocalizacao());
                    destino.setDescricao(dados.getDescricao());
                    destino.setMediaAvaliacoes(dados.getMediaAvaliacoes());
                    destino.setTotalAvaliacoes(dados.getTotalAvaliacoes());
                    return destinoRepository.save(destino);
                }).orElse(null);
    }

    // EXCLUIR DESTINO
    public boolean excluir(Long id) {
        if (destinoRepository.existsById(id)) {
            destinoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // AVALIAR DESTINO
    public Destino avaliarDestino(Long id, int nota) {
        Optional<Destino> opt = destinoRepository.findById(id);
        if (opt.isEmpty()) return null;

        Destino destino = opt.get();

        double mediaAtual = destino.getMediaAvaliacoes();
        int totalAtual = destino.getTotalAvaliacoes();

        double novaMedia = ((mediaAtual * totalAtual) + nota) / (totalAtual + 1);

        destino.setMediaAvaliacoes(novaMedia);
        destino.setTotalAvaliacoes(totalAtual + 1);

        return destinoRepository.save(destino);
    }
}
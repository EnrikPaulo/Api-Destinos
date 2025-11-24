package br.com.agenciaviagem.apidestinos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.agenciaviagem.apidestinos.model.Destino;


public interface DestinoRepository extends JpaRepository<Destino, Long> {
}
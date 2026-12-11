package com.projeto.evento.repository;

import com.projeto.evento.entity.Eventos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventosRepository extends JpaRepository<Eventos, Long> {

    Page<Eventos> findByAtivoTrue(Pageable pageable);

    Optional<Eventos> findByIdAndAtivoTrue(Long id);

}
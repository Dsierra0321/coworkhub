package com.coworkhub.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.coworkhub.negocio.model.Incident;
import com.coworkhub.presentacion.dto.RespuestaIncident;

public interface RepositorioIncidencias extends JpaRepository<Incident, Long> {

    boolean existsByReservaId(Long id);

    @Query("""
            select new com.coworkhub.presentacion.dto.RespuestaIncident(
                e.id, e.reserva.id, e.type,
                e.description, e.createdAt
            )
            from Incident e
            where e.reserva.sala.id = :id
            order by e.createdAt desc, e.id desc
            """)
    List<RespuestaIncident> listar(@Param("id") Long id);

    @Query("""
            select new com.coworkhub.presentacion.dto.RespuestaIncident(
                e.id, e.reserva.id, e.type,
                e.description, e.createdAt
            )
            from Incident e
            where e.id = :id
            """)
    RespuestaIncident respuesta(@Param("id") Long id);
}

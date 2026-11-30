package com.coworkhub.negocio.service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.coworkhub.negocio.excepcion.RecursoNoEncontradoException;
import com.coworkhub.negocio.excepcion.ReglaNegocioException;
import com.coworkhub.negocio.model.EstadoReserva;
import com.coworkhub.negocio.model.Incident;
import com.coworkhub.negocio.model.IncidentType;
import com.coworkhub.negocio.model.Reserva;
import com.coworkhub.persistence.repository.RepositorioIncidencias;
import com.coworkhub.persistence.repository.RepositorioReservas;
import com.coworkhub.persistence.repository.RepositorioSalas;
import com.coworkhub.presentacion.dto.RespuestaIncident;
import com.coworkhub.presentacion.dto.ResumenIncident;
import com.coworkhub.presentacion.dto.SolicitudIncident;

@Service
@Transactional(readOnly = true)
public class ServicioIncidenciasImpl implements ServicioIncidencias {

    private final RepositorioIncidencias repositorio;
    private final RepositorioReservas reservas;
    private final RepositorioSalas destinos;
    private final Clock reloj;

    public ServicioIncidenciasImpl(RepositorioIncidencias repositorio,
                                   RepositorioReservas reservas,
                                   RepositorioSalas destinos,
                                   Clock reloj) {
        this.repositorio = repositorio;
        this.reservas = reservas;
        this.destinos = destinos;
        this.reloj = reloj;
    }

    @Override
    @Transactional
    public RespuestaIncident crear(Long id, SolicitudIncident solicitud) {
        Reserva reserva = reservas.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reserva", id));

        if (reserva.getEstado() != EstadoReserva.COMPLETADA
                && reserva.getEstado() != EstadoReserva.CONFIRMADA) {
            throw new ReglaNegocioException("EX-01", "Estado de reserva no permitido");
        }

        if (repositorio.existsByReservaId(id)) {
            throw new ReglaNegocioException("EX-02", "La reserva ya tiene incidencia");
        }

        try {
            Incident registro = repositorio.saveAndFlush(
                    new Incident(
                            reserva,
                            solicitud.tipo(),
                            solicitud.descripcion(),
                            LocalDateTime.now(reloj)
                    )
            );

            return repositorio.respuesta(registro.getId());
        } catch (DataIntegrityViolationException ex) {
            throw new ReglaNegocioException("EX-02", "La reserva ya tiene incidencia");
        }
    }

    @Override
    public List<RespuestaIncident> listar(Long id) {
        if (!destinos.existsById(id)) {
            throw new RecursoNoEncontradoException("Sala", id);
        }

        return repositorio.listar(id);
    }

    @Override
    public ResumenIncident resumen(Long id) {
        List<RespuestaIncident> datos = listar(id);

        Map<IncidentType, Long> porTipo = new EnumMap<>(IncidentType.class);
        datos.forEach(respuesta -> porTipo.merge(respuesta.tipo(), 1L, Long::sum));

        return new ResumenIncident(id, datos.size(), porTipo);
    }
}

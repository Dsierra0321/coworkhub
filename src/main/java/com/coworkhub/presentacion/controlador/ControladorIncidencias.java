package com.coworkhub.presentacion.controlador;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.coworkhub.negocio.service.ServicioIncidencias;
import com.coworkhub.presentacion.dto.RespuestaIncident;
import com.coworkhub.presentacion.dto.ResumenIncident;
import com.coworkhub.presentacion.dto.SolicitudIncident;
import com.coworkhub.security.config.Permisos;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@Tag(name = "Incidencias")
@RequestMapping("/api")
public class ControladorIncidencias {

    private final ServicioIncidencias servicio;

    public ControladorIncidencias(ServicioIncidencias servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/reservas/{id}/incidencia")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('MIEMBRO') and @autorizacion.esDuenoDeLaReserva(authentication, #id)")
    @Operation(summary = "Registrar incidencia")
    public RespuestaIncident crear(@PathVariable Long id,
                                   @Valid @RequestBody SolicitudIncident solicitud) {
        return servicio.crear(id, solicitud);
    }

    @GetMapping("/salas/{id}/incidencias")
    @PreAuthorize(Permisos.STAFF)
    @Operation(summary = "Listar incidencias")
    public List<RespuestaIncident> listar(@PathVariable Long id) {
        return servicio.listar(id);
    }

    @GetMapping("/salas/{id}/incidencias/resumen")
    @PreAuthorize(Permisos.STAFF)
    @Operation(summary = "Resumen de incidencias")
    public ResumenIncident resumen(@PathVariable Long id) {
        return servicio.resumen(id);
    }
}

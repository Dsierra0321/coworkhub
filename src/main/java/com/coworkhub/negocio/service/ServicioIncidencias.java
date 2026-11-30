package com.coworkhub.negocio.service;

import java.util.List;

import com.coworkhub.presentacion.dto.RespuestaIncident;
import com.coworkhub.presentacion.dto.ResumenIncident;
import com.coworkhub.presentacion.dto.SolicitudIncident;

public interface ServicioIncidencias {

    RespuestaIncident crear(Long id, SolicitudIncident solicitud);

    List<RespuestaIncident> listar(Long id);

    ResumenIncident resumen(Long id);
}

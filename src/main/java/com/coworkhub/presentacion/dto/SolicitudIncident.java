package com.coworkhub.presentacion.dto;

import com.coworkhub.negocio.model.IncidentType;
import jakarta.validation.constraints.*;

public record SolicitudIncident(
    @NotNull IncidentType tipo,
    @NotBlank @Size(max = 500) String descripcion
) {}

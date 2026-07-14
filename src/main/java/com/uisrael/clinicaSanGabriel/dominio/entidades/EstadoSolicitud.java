package com.uisrael.clinicaSanGabriel.dominio.entidades;

/** Ciclo de vida de una solicitud/orden de mantenimiento. */
public enum EstadoSolicitud {
    PENDIENTE,
    ASIGNADA,
    EN_PROCESO,
    FINALIZADA,
    CERRADA,
    CANCELADA
}

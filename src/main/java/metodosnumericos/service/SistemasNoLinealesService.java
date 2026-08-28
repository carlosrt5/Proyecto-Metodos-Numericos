package metodosnumericos.service;

import metodosnumericos.dto.request.sistemasnolineales.NewtonRaphsonNoLinealRequest;
import metodosnumericos.dto.request.sistemasnolineales.PuntoFijoNoLinealRequest;
import metodosnumericos.dto.response.sistemasnolineales.NewtonRaphsonNoLinealRespuesta;
import metodosnumericos.dto.response.sistemasnolineales.PuntoFijoNoLinealRespuesta;

/**
 * Contrato de servicio para métodos de solución de Sistemas de Ecuaciones No Lineales.
 */
public interface SistemasNoLinealesService {
    PuntoFijoNoLinealRespuesta resolverPuntoFijo(PuntoFijoNoLinealRequest request);
    NewtonRaphsonNoLinealRespuesta resolverNewtonRaphson(NewtonRaphsonNoLinealRequest request);
}
package metodosnumericos.service;

import metodosnumericos.dto.request.integracion.IntegracionMultipleRequest;
import metodosnumericos.dto.request.integracion.Simpson13Request;
import metodosnumericos.dto.request.integracion.Simpson38Request;
import metodosnumericos.dto.request.integracion.TrapecioRequest;
import metodosnumericos.dto.response.integracion.IntegracionMultipleRespuesta;
import metodosnumericos.dto.response.integracion.Simpson13Respuesta;
import metodosnumericos.dto.response.integracion.Simpson38Respuesta;
import metodosnumericos.dto.response.integracion.TrapecioRespuesta;

public interface IntegracionService {
    TrapecioRespuesta calcularTrapecio(TrapecioRequest request);
    Simpson13Respuesta calcularSimpson13(Simpson13Request request);
    Simpson38Respuesta calcularSimpson38(Simpson38Request request);
    IntegracionMultipleRespuesta calcularMultiple(IntegracionMultipleRequest request);
}
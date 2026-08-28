package metodosnumericos.service;

import metodosnumericos.dto.request.ajustecurvas.DiferenciasDivididasRequest;
import metodosnumericos.dto.request.ajustecurvas.LagrangeRequest;
import metodosnumericos.dto.request.ajustecurvas.RegresionLinealRequest;
import metodosnumericos.dto.request.ajustecurvas.RegresionMultipleRequest;
import metodosnumericos.dto.request.ajustecurvas.RegresionPolinomialRequest;
import metodosnumericos.dto.response.ajustecurvas.DiferenciasDivididasRespuesta;
import metodosnumericos.dto.response.ajustecurvas.LagrangeRespuesta;
import metodosnumericos.dto.response.ajustecurvas.RegresionLinealRespuesta;
import metodosnumericos.dto.response.ajustecurvas.RegresionMultipleRespuesta;
import metodosnumericos.dto.response.ajustecurvas.RegresionPolinomialRespuesta;

public interface AjusteCurvasService {
    DiferenciasDivididasRespuesta diferenciasDivididas(DiferenciasDivididasRequest request);
    LagrangeRespuesta lagrange(LagrangeRequest request);
    RegresionLinealRespuesta regresionLineal(RegresionLinealRequest request);
    RegresionPolinomialRespuesta regresionPolinomial(RegresionPolinomialRequest request);
    RegresionMultipleRespuesta regresionMultiple(RegresionMultipleRequest request);
}
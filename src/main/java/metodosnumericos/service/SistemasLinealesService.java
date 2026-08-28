package metodosnumericos.service;

import metodosnumericos.dto.request.sistemaslineales.DeterminanteRequest;
import metodosnumericos.dto.request.sistemaslineales.EliminacionGaussianaRequest;
import metodosnumericos.dto.request.sistemaslineales.GaussJordanRequest;
import metodosnumericos.dto.request.sistemaslineales.GaussSeidelRequest;
import metodosnumericos.dto.request.sistemaslineales.JacobiRequest;
import metodosnumericos.dto.response.sistemaslineales.DeterminanteRespuesta;
import metodosnumericos.dto.response.sistemaslineales.EliminacionGaussianaRespuesta;
import metodosnumericos.dto.response.sistemaslineales.GaussJordanRespuesta;
import metodosnumericos.dto.response.sistemaslineales.GaussSeidelRespuesta;
import metodosnumericos.dto.response.sistemaslineales.JacobiRespuesta;

public interface SistemasLinealesService {
    DeterminanteRespuesta calcularDeterminante(DeterminanteRequest request);
    EliminacionGaussianaRespuesta eliminacionGaussiana(EliminacionGaussianaRequest request);
    GaussJordanRespuesta gaussJordan(GaussJordanRequest request);
    JacobiRespuesta jacobi(JacobiRequest request);
    GaussSeidelRespuesta gaussSeidel(GaussSeidelRequest request);
}
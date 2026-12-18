package isw.denguebackend.service;

import isw.denguebackend.dto.EdadSexoDTO;
import isw.denguebackend.dto.MatrizDTO;
import isw.denguebackend.dto.PorDepartamentoDTO;
import isw.denguebackend.dto.ResumenDTO;
import isw.denguebackend.dto.TendenciaDTO;
import isw.denguebackend.repository.CasosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CasosService {

    @Autowired
    CasosRepository casosRepository;

    public List<TendenciaDTO> tendencia(String enfermedad, Long idDepartamento) {
        return casosRepository.tendencia(enfermedad, idDepartamento);
    }

    public ResumenDTO resumen(String enfermedad, Long idDepartamento) {
        return casosRepository.resumen(enfermedad, idDepartamento);
    }

    public List<EdadSexoDTO> edadSexo(String enfermedad, Long idDepartamento) {
        return casosRepository.edadSexo(enfermedad, idDepartamento);
    }

    public List<MatrizDTO> matrizSemanal(String enfermedad, int anio) {
        return casosRepository.matrizSemanal(enfermedad, anio);
    }

    public List<PorDepartamentoDTO> porDepartamento(String enfermedad) {
        return casosRepository.porDepartamento(enfermedad);
    }
}

package isw.denguebackend.controller;

import isw.denguebackend.dto.EdadSexoDTO;
import isw.denguebackend.dto.MatrizDTO;
import isw.denguebackend.dto.PorDepartamentoDTO;
import isw.denguebackend.dto.ResumenDTO;
import isw.denguebackend.dto.TendenciaDTO;
import isw.denguebackend.service.CasosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/casos")
public class CasosController {

    @Autowired
    private CasosService casosService;

    @GetMapping("/tendencia")
    public ResponseEntity<List<TendenciaDTO>> tendencia(
            @RequestParam String enfermedad,
            @RequestParam(required = false) Long idDepartamento) {
        return ResponseEntity.ok(casosService.tendencia(enfermedad, idDepartamento));
    }

    @GetMapping("/resumen")
    public ResponseEntity<ResumenDTO> resumen(
            @RequestParam String enfermedad,
            @RequestParam(required = false) Long idDepartamento) {
        return ResponseEntity.ok(casosService.resumen(enfermedad, idDepartamento));
    }

    @GetMapping("/edad-sexo")
    public ResponseEntity<List<EdadSexoDTO>> edadSexo(
            @RequestParam String enfermedad,
            @RequestParam(required = false) Long idDepartamento) {
        return ResponseEntity.ok(casosService.edadSexo(enfermedad, idDepartamento));
    }

    @GetMapping("/matriz-semanal")
    public ResponseEntity<List<MatrizDTO>> matrizSemanal(
            @RequestParam String enfermedad,
            @RequestParam int anio) {
        return ResponseEntity.ok(casosService.matrizSemanal(enfermedad, anio));
    }

    @GetMapping("/por-departamento")
    public ResponseEntity<List<PorDepartamentoDTO>> porDepartamento(
            @RequestParam String enfermedad) {
        return ResponseEntity.ok(casosService.porDepartamento(enfermedad));
    }
}

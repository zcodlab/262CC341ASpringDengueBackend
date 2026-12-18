package isw.denguebackend.dto;

public record PorDepartamentoDTO(Long idDepartamento, Long confirmados, Long probables,
                                 Long total, Long fallecidos) {}
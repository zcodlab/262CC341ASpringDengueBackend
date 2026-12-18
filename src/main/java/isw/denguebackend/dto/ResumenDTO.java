package isw.denguebackend.dto;

public record ResumenDTO(Long total,Long confirmados, Long probables,
                         Long recuperados, Long fallecidos, Long gestantes) {
}

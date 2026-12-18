package isw.denguebackend.repository;

import isw.denguebackend.dto.*;
import isw.denguebackend.model.Casos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CasosRepository extends JpaRepository<Casos,Long> {
    @Query("SELECT new isw.denguebackend.dto.TendenciaDTO(c.anio, c.semana, COUNT(c)) FROM Casos c " +
            "WHERE c.enfermedad = :enfermedad " +
            "AND (:idDepartamento IS NULL OR c.idDepartamento = :idDepartamento) " +
            "GROUP BY c.anio, c.semana ORDER BY c.anio, c.semana")
    List<TendenciaDTO> tendencia(@Param("enfermedad") String enfermedad,
                                 @Param("idDepartamento") Long idDepartamento);

    @Query("SELECT new isw.denguebackend.dto.ResumenDTO(COUNT(c), " +
            "SUM(CASE WHEN c.clasificacion = 'CONFIRMADO' THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN c.clasificacion = 'PROBABLE' THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN c.condicion = 'RECUPERADO' THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN c.condicion = 'FALLECIDO' THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN c.gestante = true THEN 1 ELSE 0 END)) FROM Casos c " +
            "WHERE c.enfermedad = :enfermedad " +
            "AND (:idDepartamento IS NULL OR c.idDepartamento = :idDepartamento)")
    ResumenDTO resumen(@Param("enfermedad") String enfermedad, @Param("idDepartamento") Long idDepartamento);
    @Query("SELECT new isw.denguebackend.dto.EdadSexoDTO(c.cursoVida, c.sexo, COUNT(c)) FROM Casos c " +
            "WHERE c.enfermedad = :enfermedad " +
            "AND (:idDepartamento IS NULL OR c.idDepartamento = :idDepartamento) " +
            "GROUP BY c.cursoVida, c.sexo")
    List<EdadSexoDTO> edadSexo(@Param("enfermedad") String enfermedad,
                               @Param("idDepartamento") Long idDepartamento);

    @Query("SELECT new isw.denguebackend.dto.MatrizDTO(c.idDepartamento, c.semana, COUNT(c)) FROM Casos c " +
            "WHERE c.enfermedad = :enfermedad AND c.anio = :anio " +
            "GROUP BY c.idDepartamento, c.semana ORDER BY c.idDepartamento, c.semana")
    List<MatrizDTO> matrizSemanal(@Param("enfermedad") String enfermedad,
                                  @Param("anio") int anio);


    @Query("SELECT new isw.denguebackend.dto.PorDepartamentoDTO(c.idDepartamento, " +
            "SUM(CASE WHEN c.clasificacion = 'CONFIRMADO' THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN c.clasificacion = 'PROBABLE' THEN 1 ELSE 0 END), " +
            "COUNT(c), " +
            "SUM(CASE WHEN c.condicion = 'FALLECIDO' THEN 1 ELSE 0 END)) FROM Casos c " +
            "WHERE c.enfermedad = :enfermedad GROUP BY c.idDepartamento")
    List<PorDepartamentoDTO> porDepartamento(@Param("enfermedad") String enfermedad);
}

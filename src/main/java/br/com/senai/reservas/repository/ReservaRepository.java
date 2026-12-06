package br.com.senai.reservas.repository;

import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Filtros da listagem. "SalaId" navega pela relação: reserva.sala.id
    List<Reserva> findBySalaId(Long salaId);

    List<Reserva> findByStatus(StatusReserva status);

    List<Reserva> findBySalaIdAndStatus(Long salaId, StatusReserva status);

    /*
     * Conflito de horário no CADASTRO.
     * Dois períodos se cruzam quando: inicioExistente < fimNovo E fimExistente > inicioNovo.
     * Usar < e > (e não <= e >=) garante que 14h-16h NÃO conflita com 16h-18h.
     */
    @Query("""
            select count(r) > 0 from Reserva r
            where r.sala.id = :salaId
              and r.status = :status
              and r.dataHoraInicio < :fim
              and r.dataHoraFim > :inicio
            """)
    boolean existeConflito(@Param("salaId") Long salaId,
                           @Param("status") StatusReserva status,
                           @Param("inicio") LocalDateTime inicio,
                           @Param("fim") LocalDateTime fim);

    // Conflito de horário na ATUALIZAÇÃO: mesma regra, ignorando a própria reserva
    @Query("""
            select count(r) > 0 from Reserva r
            where r.sala.id = :salaId
              and r.id <> :reservaId
              and r.status = :status
              and r.dataHoraInicio < :fim
              and r.dataHoraFim > :inicio
            """)
    boolean existeConflitoExceto(@Param("salaId") Long salaId,
                                 @Param("reservaId") Long reservaId,
                                 @Param("status") StatusReserva status,
                                 @Param("inicio") LocalDateTime inicio,
                                 @Param("fim") LocalDateTime fim);
}

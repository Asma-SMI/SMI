package com.example.TCEDomi.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import com.example.TCEDomi.Models.TceDomiciliationDto;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class DomiciliationRepository {

    @PersistenceContext
    private EntityManager em;

    public List<TceDomiciliationDto> findTceByNoPieceClient(String noPieceClient) {
        String sql = """
            SELECT v.no_piece_client, v.code_cloture, a.etat, a.code_apurement
            FROM domi.VUE_CONS_DOMI v
            LEFT JOIN domi.apurement a ON v.code_apurement = a.code_apurement
            WHERE v.no_piece_client = :noPieceClient
            AND v.code_cloture IN ('F', 'D')
        """;

        Query query = em.createNativeQuery(sql);
        query.setParameter("noPieceClient", noPieceClient);

        List<Object[]> results = query.getResultList();

        return results.stream()
                .map(r -> new TceDomiciliationDto(
                        r[0] != null ? r[0].toString() : null,
                        r[1] != null ? r[1].toString() : null,
                        r[2] != null ? r[2].toString() : null,
                        r[3] != null ? r[3].toString() : null
                ))
                .collect(Collectors.toList());
    }
}

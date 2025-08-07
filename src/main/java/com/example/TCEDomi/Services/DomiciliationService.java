package com.example.TCEDomi.Services;

import com.example.TCEDomi.Models.TceDomiciliationDto;
import com.example.TCEDomi.Repositories.DomiciliationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DomiciliationService {

    private final DomiciliationRepository repository;

    public DomiciliationService(DomiciliationRepository repository) {
        this.repository = repository;
    }

    public List<TceDomiciliationDto> getTcesByNoPieceClient(String noPieceClient) {
        return repository.findTceByNoPieceClient(noPieceClient);
    }


}


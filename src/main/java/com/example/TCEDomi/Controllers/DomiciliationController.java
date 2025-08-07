package com.example.TCEDomi.Controllers;

import com.example.TCEDomi.Models.TceDomiciliationDto;
import com.example.TCEDomi.Services.DomiciliationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tces")
public class DomiciliationController {
    private final DomiciliationService service;

    public DomiciliationController(DomiciliationService service) {
        this.service = service;
    }

    @GetMapping("/{noPieceClient}")
    public List<TceDomiciliationDto> getTceByNoPieceClient(@PathVariable String noPieceClient) {
        return service.getTcesByNoPieceClient(noPieceClient);
    }

}

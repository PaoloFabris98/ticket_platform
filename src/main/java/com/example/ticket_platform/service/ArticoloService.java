package com.example.ticket_platform.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ticket_platform.model.Articolo;
import com.example.ticket_platform.model.Codice;
import com.example.ticket_platform.model.Magazzino;
import com.example.ticket_platform.repository.ArticoloRepository;

@Service
public class ArticoloService {
    @Autowired
    private ArticoloRepository articoloRepository;
    @Autowired
    private MagazzinoService magazzinoService;

    public List<Articolo> findAllByCode(List<Codice> codici, List<Magazzino> magazzini) {
        List<Articolo> articoli = new ArrayList<>();

        for (Magazzino magazzino : magazzini) {
            Articolo articolo = magazzinoService.getArticoloByCodeList(codici, magazzino);
            if (articolo != null) {
                articoli.add(articolo);
            }
        }

        return articoli;
    }

}

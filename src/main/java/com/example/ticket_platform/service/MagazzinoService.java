package com.example.ticket_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ticket_platform.model.Articolo;
import com.example.ticket_platform.model.Codice;
import com.example.ticket_platform.model.Magazzino;
import com.example.ticket_platform.model.Ticket;
import com.example.ticket_platform.model.User;
import com.example.ticket_platform.repository.MagazzinoRepository;

@Service
public class MagazzinoService {
    @Autowired
    private MagazzinoRepository magazzinoRepository;

    public Articolo getArticoloById(Integer id, Magazzino magazzino) {
        for (Articolo articolo : magazzino.getArticoli()) {
            if (articolo.getId() == id) {
                return articolo;
            }
        }
        return null;
    }

    public Articolo getArticoloByName(String name, Magazzino magazzino) {
        for (Articolo articolo : magazzino.getArticoli()) {
            if (articolo.getName().equals(name)) {
                return articolo;
            }
        }
        return null;
    }

    public Articolo getArticoloByCodeList(List<Codice> codiceT, Magazzino magazzino) {
        for (Articolo articolo : magazzino.getArticoli()) {
            for (Codice codiceTemp : articolo.getCodici()) {
                for (Codice codiceTemp1 : codiceT) {
                    if (codiceTemp.getCode().equals(codiceTemp1.getCode())) {
                        return articolo;
                    }
                }
            }
        }
        return null;
    }

    public Boolean notNull(Articolo articolo, Ticket ticket) {
        if (getArticoloByCodeList(articolo.getCodici(), ticket.getOperatore().getVanKit()).getQuantità() == null) {
            return true;
        }
        return false;
    }

    public Boolean notZero(Articolo articolo, Ticket ticket) {
        if (getArticoloByCodeList(articolo.getCodici(), ticket.getOperatore().getVanKit()).getQuantità() == 0) {
            return true;
        }
        return false;
    }
}

package com.tiendaapp.service;

import com.tiendaapp.modelo.Categoria;
import com.tiendaapp.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private  final CategoriaRepository repo;
    public CategoriaService (CategoriaRepository r){
        this.repo = r;
    }
    public List<Categoria> listarTodas(){
        return repo.findAll();
    }
}

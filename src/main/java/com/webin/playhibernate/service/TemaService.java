package com.webin.playhibernate.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.webin.playhibernate.model.Tema;
import com.webin.playhibernate.repository.ITemaRepository;

@Service
public class TemaService implements ITemaService {
    
    @Autowired
    private ITemaRepository repo;

    @Override
    public List<Tema> getTemas() {
        List<Tema> listaTemas = repo.findAll();
        return listaTemas;
    }

    @SuppressWarnings("null")
    @Override
    public void saveTema(Tema cur) {
        repo.save(cur);
    }

    
    @SuppressWarnings("null")
    @Override
    public void deleteTema(Long id) {
        repo.deleteById(id);
    }

    @SuppressWarnings("null")
    @Override
    public Tema findTema(Long id) {
        Tema cur = repo.findById(id).orElse(null);
        return cur;        
    }


    @SuppressWarnings("null")
    @Override
    public void editTema(Tema cur) {
        repo.save(cur);
    }
}

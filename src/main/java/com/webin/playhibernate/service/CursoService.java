package com.webin.playhibernate.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webin.playhibernate.dto.CursoTemaDTO;
import com.webin.playhibernate.model.Curso;
import com.webin.playhibernate.repository.ICursoRepository;

@Service
public class CursoService implements ICursoService{

    @Autowired
    private ICursoRepository repo;

    @Override
    public List<Curso> getCursos() {
        List<Curso> listaCursos = repo.findAll();
        return listaCursos;
    }

    @SuppressWarnings("null")
    @Override
    public void saveCurso(Curso cur) {
        repo.save(cur);
    }

    
    @SuppressWarnings("null")
    @Override
    public void deleteCurso(Long id) {
        repo.deleteById(id);
    }

    @SuppressWarnings("null")
    @Override
    public Curso findCurso(Long id) {
        Curso cur = repo.findById(id).orElse(null);
        return cur;        
    }


    @SuppressWarnings("null")
    @Override
    public void editCurso(Curso cur) {
        repo.save(cur);
    }

    @Override
    public CursoTemaDTO getTemasporcurso(Long idCurso) {
        CursoTemaDTO curtemDTO = new CursoTemaDTO();
        
        Curso curso = this.findCurso(idCurso);
        curtemDTO.setNombreCurso(curso.getNombre());
        curtemDTO.setListaTemas(curso.getListaTemas());

        return curtemDTO;
    }

    @Override
    public List<Curso> getCursosxNombre(String nombreCurso) {
        List<Curso> listacursos = this.getCursos();
        List<Curso> listarespuestaCursos = new ArrayList<Curso>();
        for (Curso curso : listacursos) {
            if (curso.getNombre() != null && curso.getNombre().toLowerCase().contains(nombreCurso.toLowerCase())) {
                listarespuestaCursos.add(curso);
            }
        }
        return listarespuestaCursos;  
    }
}

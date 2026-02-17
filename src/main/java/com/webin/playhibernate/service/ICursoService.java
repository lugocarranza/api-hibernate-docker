package com.webin.playhibernate.service;
import java.util.List;

import com.webin.playhibernate.dto.CursoTemaDTO;
import com.webin.playhibernate.model.Curso;

public interface ICursoService {
    
    public List<Curso> getCursos();

    public void saveCurso(Curso curso);

    public void deleteCurso(Long id);

    public Curso findCurso(Long id);

    public void editCurso(Curso curso);

    public CursoTemaDTO getTemasporcurso(Long idCurso);

    public List<Curso> getCursosxNombre(String nombreCurso);
}

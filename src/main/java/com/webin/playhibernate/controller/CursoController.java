package com.webin.playhibernate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.webin.playhibernate.dto.CursoTemaDTO;
import com.webin.playhibernate.model.Curso;
import com.webin.playhibernate.model.Tema;
import com.webin.playhibernate.service.ICursoService;
import com.webin.playhibernate.service.ITemaService;

@RestController
public class CursoController {       
    @Autowired
    private ICursoService cursoService;
    @Autowired
    private ITemaService temaService;

    @PostMapping("curso/01_crear_curso")
    public String crearCurso(@RequestBody Curso curso){
        cursoService.saveCurso(curso);
        return  "El curso fue creado correctamente";
    }

    @PostMapping("curso/02_crear_tema_curso")
    public String crearTemaconAsignacion(@RequestBody Tema tema, @RequestParam Long IdCurso){
        temaService.saveTema(tema);
        Curso curso = cursoService.findCurso(IdCurso);
        List<Tema> listaTemas = curso.getListaTemas();
        listaTemas.add(tema);
        cursoService.saveCurso(curso);
        return  "El tema fue creado correctamente";
    }

    @GetMapping("curso/03_listarCursos")
    public List<Curso> getCursos(){
        return cursoService.getCursos();
    }

    @GetMapping("curso/04_temas_curso/{idCurso}")
    public CursoTemaDTO getTemasCurso(@PathVariable Long idCurso){                
        return cursoService.getTemasporcurso(idCurso);
    }

    @GetMapping("curso/05_cursos_nombre/{nombreCurso}")
    public List<Curso> getCursosxNombre(@PathVariable String nombreCurso){
        return cursoService.getCursosxNombre(nombreCurso);      
    }

    @PutMapping("curso/06_modificar_curso")
    public Curso updateCurso(@RequestBody Curso curso){
        cursoService.saveCurso(curso);    
        return cursoService.findCurso(curso.getId_curso());
    }
    
    @PutMapping("curso/07_modificar_tema")
    public Tema updateTema(@RequestBody Tema tem){
        temaService.saveTema(tem);    
        return temaService.findTema(tem.getId_tema());
    }
}

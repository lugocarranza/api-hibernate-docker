package com.webin.playhibernate.dto;

import java.util.List;

import com.webin.playhibernate.model.Tema;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class CursoTemaDTO {
    private String nombreCurso;
    private List<Tema> listaTemas;    
}

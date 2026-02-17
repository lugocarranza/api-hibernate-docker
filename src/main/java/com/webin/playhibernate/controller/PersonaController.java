package com.webin.playhibernate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.webin.playhibernate.dto.PersonaMascotaDTO;
import com.webin.playhibernate.model.Persona;
import com.webin.playhibernate.service.IPersonaService;

@RestController
public class PersonaController {
    
    @Autowired
    private IPersonaService interPersona;

    @GetMapping("personas/traer")
    public List<Persona> getPersonas(){
        return interPersona.getPersonas();
    }

    @PostMapping("personas/crear")
    public String crearPersona(@RequestBody Persona perso){
        interPersona.savePersona(perso);
        return  "La persona fue creada correctamente";
    }

    @DeleteMapping("personas/borrar/{id}")
    public String deletePersona(@PathVariable Long id){
        interPersona.deletePersona(id);
        return "La persona fue eliminada correctamente";
    }

    @PutMapping("personas/editar")
    public Persona editPersona(@RequestBody Persona perso){
            interPersona.editPersona(perso);
            return interPersona.findPersona(perso.getId());
    }

    @GetMapping("personas/traerDTOduenomascota")
    public List<PersonaMascotaDTO> getPersonasMascotaDTO(){
        return interPersona.getPersonaMascota();
    }
    
}

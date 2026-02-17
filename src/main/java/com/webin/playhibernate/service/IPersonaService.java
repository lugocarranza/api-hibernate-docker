package com.webin.playhibernate.service;
import java.util.List;

import com.webin.playhibernate.dto.PersonaMascotaDTO;
import com.webin.playhibernate.model.Persona;

public interface IPersonaService {

    public List<Persona> getPersonas();

    public void savePersona(Persona perso);

    public void deletePersona(Long id);

    public Persona findPersona(Long id);

    public void editPersona(Persona perso);

    public List<PersonaMascotaDTO> getPersonaMascota();
    
}

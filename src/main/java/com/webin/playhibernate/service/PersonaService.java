package com.webin.playhibernate.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webin.playhibernate.dto.PersonaMascotaDTO;
import com.webin.playhibernate.model.Mascota;
import com.webin.playhibernate.model.Persona;
import com.webin.playhibernate.repository.IPersonaRepository;

@Service
public class PersonaService implements IPersonaService{
        
    @Autowired
    private IPersonaRepository persoRepository;

    @Override
    public List<Persona> getPersonas() {
        List<Persona> listaPersonas = persoRepository.findAll();
        return listaPersonas;
    }

    @SuppressWarnings("null")
    @Override
    public void savePersona(Persona perso) {
        persoRepository.save(perso);
    }

    
    @SuppressWarnings("null")
    @Override
    public void deletePersona(Long id) {
        persoRepository.deleteById(id);
    }

    @SuppressWarnings("null")
    @Override
    public Persona findPersona(Long id) {
        Persona perso = persoRepository.findById(id).orElse(null);
        return perso;        
    }

    @SuppressWarnings("null")
    @Override
    public void editPersona(Persona perso) {
        persoRepository.save(perso);
    }

    
    @Override
    public List<PersonaMascotaDTO> getPersonaMascota() {
        List<Persona> listaPersonas = this.getPersonas();
        List<PersonaMascotaDTO> listadofiltrado = new ArrayList<PersonaMascotaDTO>();
        PersonaMascotaDTO dto;
        for(Persona per: listaPersonas){
            for(Mascota mas:per.getListaMascotas()){
                dto = new PersonaMascotaDTO();

                dto.setNombre_duenio(per.getNombre());
                dto.setApellido_duenio(per.getApellido());
                dto.setNombre_mascota(mas.getNombre());
                dto.setEspecie(mas.getEspecie());
                dto.setRaza(mas.getRaza());
                listadofiltrado.add(dto);
            }
        }
        return listadofiltrado;
    }
}

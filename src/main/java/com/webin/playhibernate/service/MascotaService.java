package com.webin.playhibernate.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webin.playhibernate.model.Mascota;
import com.webin.playhibernate.repository.IMascotaRepository;

@Service
public class MascotaService implements IMascotaService{

    @Autowired
    private IMascotaRepository mascoRepository;

    @SuppressWarnings("null")
    @Override
    public void saveMascota(Mascota mascota) {
        mascoRepository.save(mascota);
    }

    @Override
    public List<Mascota> getMascotas() {
        List<Mascota> listaMascotas = mascoRepository.findAll();
        return listaMascotas;
    }

    @SuppressWarnings("null")
    @Override
    public void deleteMascota(Long id) {
        mascoRepository.deleteById(id);
    }

    @SuppressWarnings("null")
    @Override
    public Mascota findMascota(Long id) {
        Mascota perso = mascoRepository.findById(id).orElse(null);
        return perso;        
    }

    @SuppressWarnings("null")
    @Override
    public void editMascota(Mascota mascota) {
        mascoRepository.save(mascota);
    }

    @Override
    public List<Mascota> findMascotaEspecieRaza(String especie, String raza) {
        List<Mascota> listaMascotas = this.getMascotas();
        List<Mascota> filtroMascotas = new ArrayList<Mascota>();
        for(Mascota mascota: listaMascotas){        
            if ((mascota.getEspecie() != null && mascota.getEspecie().toLowerCase().contains(especie.toLowerCase()))
                && (mascota.getRaza() != null && mascota.getRaza().toLowerCase().contains(raza.toLowerCase()))) {
                filtroMascotas.add(mascota);
            }
        }
        return filtroMascotas;
    }

}

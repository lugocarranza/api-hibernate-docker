package com.webin.playhibernate.service;
import java.util.List;

import com.webin.playhibernate.model.Mascota;

public interface IMascotaService {

    public List<Mascota> getMascotas();

    public void saveMascota(Mascota mascota);
  
    public void deleteMascota(Long id);

    public Mascota findMascota(Long id);

    public void editMascota(Mascota mascota);

    public List<Mascota> findMascotaEspecieRaza(String especie, String raza);

}

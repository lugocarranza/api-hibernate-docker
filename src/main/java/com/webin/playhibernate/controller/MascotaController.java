package com.webin.playhibernate.controller;

import org.springframework.web.bind.annotation.RestController;
import com.webin.playhibernate.service.IMascotaService;
import com.webin.playhibernate.model.Mascota;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@RestController
public class MascotaController {
    
    @Autowired
    private IMascotaService interMascota;

    @GetMapping("mascotas/traer")
    public List<Mascota> getMascotas(){
        return interMascota.getMascotas();
    }

    @PostMapping("mascotas/crear")
    public String crearMascota(@RequestBody Mascota masco){
        interMascota.saveMascota(masco);
        return  "La mascota fue creada correctamente";
    }
    @DeleteMapping("mascotas/borrar/{id}")
    public String deleteMascota(@PathVariable Long id){
        interMascota.deleteMascota(id);
        return "La mascota fue eliminada correctamente";
    }

    @PutMapping("mascotas/editar")
    public Mascota editMascota(@RequestBody Mascota masco){
            interMascota.editMascota(masco);
            return interMascota.findMascota(masco.getId());
    }

    @GetMapping("mascotas/traerRazaEspecie/{raza}/{especie}")
    public List<Mascota> getMascotasxRazaEspecie(@PathVariable String raza, @PathVariable String especie){
        return interMascota.findMascotaEspecieRaza(especie,raza);
    }
}

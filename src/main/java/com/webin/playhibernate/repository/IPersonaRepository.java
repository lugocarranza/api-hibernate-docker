package com.webin.playhibernate.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.webin.playhibernate.model.Persona;

@Repository
//los parámetros de JpaRepository son Clase, tipo de dato del Id
public interface IPersonaRepository extends JpaRepository <Persona, Long>{

    
}

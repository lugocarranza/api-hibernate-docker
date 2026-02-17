package com.webin.playhibernate.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.webin.playhibernate.model.Curso;

@Repository
public interface ICursoRepository extends JpaRepository <Curso, Long>{
    
}

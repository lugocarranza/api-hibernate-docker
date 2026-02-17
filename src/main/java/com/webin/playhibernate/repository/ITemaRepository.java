package com.webin.playhibernate.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.webin.playhibernate.model.Tema;

@Repository
public interface ITemaRepository extends JpaRepository <Tema, Long>{
    
}

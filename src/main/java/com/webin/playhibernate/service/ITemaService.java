package com.webin.playhibernate.service;
import java.util.List;
import com.webin.playhibernate.model.Tema;

public interface ITemaService {
    public List<Tema> getTemas();

    public void saveTema(Tema tema);

    public void deleteTema(Long id);

    public Tema findTema(Long id);

    public void editTema(Tema tema);
}

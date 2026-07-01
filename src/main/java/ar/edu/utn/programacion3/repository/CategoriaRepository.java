package ar.edu.utn.programacion3.repository;

import ar.edu.utn.programacion3.entities.Categoria;

public class CategoriaRepository extends BaseRepository<Categoria> {

    public CategoriaRepository() {
        super(Categoria.class);
    }
}
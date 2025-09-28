
package com.example.parcial2.repositorios;
public interface PeliculaRepositorio {
    public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
        List<Pelicula> findByGenero(String genero);
    }

}

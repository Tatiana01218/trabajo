package com.example.parcial2.repositorios;

public interface SalaRepositorio {
    public interface SalaRepository extends JpaRepository<Sala, Long> {
        Optional<Sala> findByNombre(String nombre);
    }

}

package com.example.parcial2.repositorios;

public interface FuncionRepositorio {
    public interface FuncionRepository extends JpaRepository<Funcion, Long> {
        List<Funcion> findByHorarioBetween(LocalDateTime inicio, LocalDateTime fin);
    }

}

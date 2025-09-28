package com.example.parcial2.Servicios;

public class pelicula{
    @Service
    public class PeliculaService {
        @Autowired
        private PeliculaRepository repo;

        public Pelicula guardar(Pelicula pelicula) {
            return repo.save(pelicula);
        }


    }
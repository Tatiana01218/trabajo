package com.example.parcial2.Servicios;

public class Funcion {
    @Service
    public class FuncionService {
        @Autowired
        private FuncionRepository repo;

        public Funcion guardar(Funcion funcion) {
            return repo.save(funcion);
        }
    }

}

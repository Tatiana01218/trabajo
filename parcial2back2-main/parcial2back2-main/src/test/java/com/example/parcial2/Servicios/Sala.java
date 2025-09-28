package com.example.parcial2.Servicios;

public class Sala {
    @Service
    public class SalaService {
        @Autowired
        private SalaRepository repo;

        public Sala guardar(Sala sala) {
            return repo.save(sala);
        }
    }

}

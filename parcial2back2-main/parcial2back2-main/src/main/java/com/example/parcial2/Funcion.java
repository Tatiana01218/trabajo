package com.example.parcial2;
    @Entity
    public class Funcion {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDateTime horario;

        @ManyToOne
        private Pelicula pelicula;

        @ManyToOne
        private Sala sala;
    }



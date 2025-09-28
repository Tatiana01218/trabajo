package com.example.parcial2;
    @Entity
    public class Pelicula {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String titulo;
        private String genero;
        private int duracion; // en minutos

        @OneToMany(mappedBy = "pelicula")
        private List<Funcion> funciones;
    }

}

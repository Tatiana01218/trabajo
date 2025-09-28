package com.example.parcial2.DTO;

public class PeliculaDTO {
    public class PeliculaDTO {
        private Long id;
        private String titulo;
        private String genero;
        private int duracion;
    }

    public PeliculaDTO() {
    }
    public class PeliculaMapper {
        public static PeliculaDTO toDTO(Pelicula pelicula) {
            PeliculaDTO dto = new PeliculaDTO();
            dto.setId(pelicula.getId());
            dto.setTitulo(pelicula.getTitulo());
            dto.setGenero(pelicula.getGenero());
            dto.setDuracion(pelicula.getDuracion());
            return dto;
        }

        public static Pelicula toEntity(PeliculaDTO dto) {
            Pelicula pelicula = new Pelicula();
            pelicula.setId(dto.getId());
            pelicula.setTitulo(dto.getTitulo());
            pelicula.setGenero(dto.getGenero());
            pelicula.setDuracion(dto.getDuracion());
            return pelicula;
        }
    }
}

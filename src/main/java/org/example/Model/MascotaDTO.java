package org.example.Model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MascotaDTO {
    private String nombre;
    private String especie;
    private String raza;
    private Integer edad;
    private Double peso;
    private String propietario;
}
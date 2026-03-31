package org.example.Service;

import org.example.Model.Mascota;
import org.example.Model.MascotaDTO;
import org.example.Repository.MascotaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MascotaService {

    private final MascotaRepository mascotaRepository;

    // Listar todas las mascotas
    public List<MascotaDTO> listarTodas() {
        log.info("Listando todas las mascotas");
        return mascotaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    // Obtener mascota por ID
    public MascotaDTO obtenerPorId(Long id) {
        log.info("Buscando mascota con id: {}", id);
        Mascota mascota = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con id: " + id));
        return convertirADTO(mascota);
    }

    // Crear nueva mascota
    public MascotaDTO crear(MascotaDTO dto) {
        log.info("Creando nueva mascota: {}", dto.getNombre());
        Mascota mascota = convertirAEntidad(dto);
        Mascota guardada = mascotaRepository.save(mascota);
        return convertirADTO(guardada);
    }

    // Actualizar mascota existente
    public MascotaDTO actualizar(Long id, MascotaDTO dto) {
        log.info("Actualizando mascota con id: {}", id);
        Mascota mascota = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con id: " + id));

        mascota.setNombre(dto.getNombre());
        mascota.setEspecie(dto.getEspecie());
        mascota.setRaza(dto.getRaza());
        mascota.setEdad(dto.getEdad());
        mascota.setPeso(dto.getPeso());
        mascota.setPropietario(dto.getPropietario());

        return convertirADTO(mascotaRepository.save(mascota));
    }

    // Eliminar mascota
    public void eliminar(Long id) {
        log.info("Eliminando mascota con id: {}", id);
        if (!mascotaRepository.existsById(id)) {
            throw new RuntimeException("Mascota no encontrada con id: " + id);
        }
        mascotaRepository.deleteById(id);
    }

    // Convertir Entidad a DTO
    private MascotaDTO convertirADTO(Mascota mascota) {
        return MascotaDTO.builder()
                .nombre(mascota.getNombre())
                .especie(mascota.getEspecie())
                .raza(mascota.getRaza())
                .edad(mascota.getEdad())
                .peso(mascota.getPeso())
                .propietario(mascota.getPropietario())
                .build();
    }

    // Convertir DTO a Entidad
    private Mascota convertirAEntidad(MascotaDTO dto) {
        return Mascota.builder()
                .nombre(dto.getNombre())
                .especie(dto.getEspecie())
                .raza(dto.getRaza())
                .edad(dto.getEdad())
                .peso(dto.getPeso())
                .propietario(dto.getPropietario())
                .build();
    }
}

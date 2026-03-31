package cl.duoc.nahuelescobar.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    @NotNull(message = "El id no puede ser nulo")
    private Long id;

    @NotBlank(message = "El nombre del paciente no puede estar vacío")
    private String patientName;

    @NotBlank(message = "La especialidad requerida no puede estar vacía")
    private String specialty;

    @NotBlank(message = "El estado no puede estar vacío (ej: PENDIENTE, EN_CURSO, FINALIZADO)")
    private String status;

    @NotNull(message = "El nivel de prioridad no puede ser nulo (ej: 1-Alta, 2-Media, 3-Baja)")
    private Integer priority;

    @NotNull(message = "La fecha de registro no puede ser nula")
    private LocalDate registrationDate;
}
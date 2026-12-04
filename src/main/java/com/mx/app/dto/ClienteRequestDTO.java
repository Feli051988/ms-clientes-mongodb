
package com.mx.app.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class ClienteRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 50, message = "El nombre no debe superar los 50 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(max = 50, message = "El apellido no debe superar los 50 caracteres")
    private String apellido;

    @NotNull(message = "La fecha de nacimiento no puede ser nula")
    @PastOrPresent(message = "La fecha de nacimiento no puede ser futura")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El sexo no puede estar vacío")
    @Pattern(regexp = "M|F", message = "El sexo debe ser M o F")
    private String sexo;

    @NotBlank(message = "El correo no puede estar vacío")
    @Size(max = 100, message = "El correo no debe superar los 100 caracteres")
    @Email(message = "Debe proporcionar un correo electrónico válido")
    private String correo;

    @NotNull(message = "El monto de inversión no puede ser nulo")
    @DecimalMin(value = "0.01", message = "El monto de inversión debe ser mayor a cero")
    private BigDecimal montoInversion;

}

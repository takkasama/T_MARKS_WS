/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.takkasama.tmarksws.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author takkasama
 */
@Data
@Schema(name = "Employee Movement Historic")
public class EmployeeMovementHistoricDTO {

    private Long id;

    @NotNull(message = "The filed date could not be null")
    private LocalDate date;

    @NotNull(message = "The filed amount could not be null")
    private Double amount;

    @Size(max = 200, message = "The max leght is of 200 characters")
    private String description;

    @NotNull(message = "The filed movement type could not be null")
    @Pattern(regexp = "I|O", message = "The format to movement type is not valide")
    @Size(max = 1, message = "The max lenght is of 1 character")
    private String movementType;

    @NotNull(message = "The filed movementName could not be null")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÜüÑñ]+$", message = "The format to movement type is not valide")
    @Size(max = 30, message = "The max leght is of 30 characters")
    private String movementName;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed employee could not be null")
    private EmployeeDTO employeeDTO;

    public EmployeeMovementHistoricDTO(EmployeeMovementHistoric employeeMovementHistoric) {
        this.id  = employeeMovementHistoric.getId();
        this.date = employeeMovementHistoric.getDate();
        this.description = employeeMovementHistoric.getDescription();
        this.movementName = employeeMovementHistoric.getMovementName();
        this.movementType  = employeeMovementHistoric.getMovementType();
        this.amount = employeeMovementHistoric.getAmount();
        this.version = employeeMovementHistoric.getVersion();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.takkasama.tmarksws.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 *
 * @author takkasama
 */
@Data
@Schema(name = "Employee Movement")
public class EmployeeMovementDTO {

    private Long id;

    @NotNull(message = "The filed status could not be null")
    @Size(max = 1, message = "The max leght is of 1 character")
    @Pattern(regexp = "Y|N", message = "The status format is not valide")
    private Boolean status;

    @NotNull(message = "The filed amount could not be null")
    private Double amountCancel;

    @NotNull(message = "The filed description could not be null")
    @Size(max = 200, message = "The max Lenght is 200 characters")
    private String description;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed employee could not be null")
    private Employee employee;

    @NotNull(message = "The filed movement could not be null")
    private Movement movement;

    public EmployeeMovementDTO(EmployeeMovement employeeMovement) {
        this.id = employeeMovement.getId();
        this.description = employeeMovement.getDescription();
        this.amountCancel = employeeMovement.getAmountCancel();
        this.status = employeeMovement.getStatus();
        this.version = employeeMovement.getVersion();
    }
}

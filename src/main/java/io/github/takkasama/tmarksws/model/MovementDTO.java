/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.takkasama.tmarksws.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 *
 * @author takkasama
 */
@Data
@Schema(name = "Movement")
public class MovementDTO {

    private Long id;

    @NotNull(message = "The filed amount could not be null")
    private Double amount;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed type movement could not be null")
    private TypeMovementDTO typeMovementDTO;

    public MovementDTO(Movement movement) {
        this.id = movement.getId();
        this.amount = movement.getAmount();
        this.version = movement.getVersion();
    }
}

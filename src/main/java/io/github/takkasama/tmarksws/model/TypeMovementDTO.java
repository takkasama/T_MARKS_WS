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
@Schema(name = "Type Movement")
public class TypeMovementDTO {

    private Long id;

    @NotNull(message = "The filed name could not be null")
    @Size(max = 30, message = "The max Lenght is 30 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format name is not valide, the valid format is Just Letters")
    private String name;

    @NotNull(message = "The filed type could not be null")
    @Size(max = 1, message = "The max leght is of 1 character")
    @Pattern(regexp = "I|O", message = "The type format is not valide")
    private String type;

    @NotNull(message = "The filed last name could not be null")
    @Size(max = 200, message = "The max Lenght is 200 characters")
    private String description;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    public TypeMovementDTO(TypeMovement typeMovement) {
        this.id = typeMovement.getId();
        this.name = typeMovement.getName();
        this.description = typeMovement.getDescription();
        this.type = typeMovement.getType();
        this.version = typeMovement.getVersion();
    }
}

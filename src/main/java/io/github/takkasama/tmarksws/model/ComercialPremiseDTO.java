/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.takkasama.tmarksws.model;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 *
 * @author takkasama
 */

@Data
@Schema(name = "Comercial Premise")
public class ComercialPremiseDTO {

    private Long id;

    private byte[] logo;

    @NotNull(message = "The filed name could not be null")
    @Size(max = 100, message = "The max Lenght is 100 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format name is not valide, the valid format is Just Letters")
    private String name;
    
    @NotNull(message = "The filed email could not be null")
    @Size(max = 200, message = "The max leght is of 200 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "The email format is not valide")
    private String email;
    
    @NotNull(message = "The filed version could not be null")
    private Long version;

    public ComercialPremiseDTO(ComercialPremise comercialPremise) {
        this.id = comercialPremise.getId();
        this.name = comercialPremise.getName();
        this.email = comercialPremise.getEmail();
        this.logo = comercialPremise.getLogo();
        this.version = comercialPremise.getVersion();
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.takkasama.tmarksws.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author takkasama
 */
@Data
@Schema(name = "Form")
public class FormDTO {

    private Long id;

    @NotNull(message = "The filed email could not be null")
    private LocalDate createdDate;

    @Size(max = 300, message = "The max leght is of 300 characters")
    private String description; 

    @NotNull(message = "The filed email could not be null")
    private Long version;

    @NotNull(message = "The filed email could not be null")
    private ComercialPremiseDTO comercialPremiseDTO;

    public FormDTO(Form form) {
        this.id = form.getId();
        this.createdDate = form.getCreatedDate();
        this.description = form.getDescription();
        this.version = form.getVersion();
    }
}

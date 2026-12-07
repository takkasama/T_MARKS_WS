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
@Schema(name = "Form Setting")
public class FormSettingDTO {

    private Long id;

    @NotNull(message = "The filed last Form could not be null")
    private LocalDate lastForm;

    @NotNull(message = "The filed time Period could not be null")
    @Size(max = 1, message = "The max leght is of 1 character")
    @Pattern(regexp = "B|W|M", message = "The time period format is not valide")
    private String timePeriod;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed comercial Premise could not be null")
    private ComercialPremiseDTO comercialPremiseDTO;

    public FormSettingDTO(FormSetting formSetting) {
        this.id = formSetting.getId();
        this.lastForm = formSetting.getLastForm();
        this.timePeriod = formSetting.getTimePeriod();
        this.version = formSetting.getVersion();
    }

}

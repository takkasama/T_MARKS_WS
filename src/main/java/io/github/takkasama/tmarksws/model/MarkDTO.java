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
@Schema(name = "Mark")
public class MarkDTO {

    private Long id;
    
    @NotNull(message = "The filed entrance could not be null")
    private LocalDate entrance;

    private LocalDate exit;

    @NotNull(message = "The filed incosistent could not be null")
    private Boolean inconsistent;

    @Size(max = 200, message = "The max leght is of 200 characters")
    private String observations;
    
    @NotNull(message = "The filed version could not be null")
    private Long version;
    
    @NotNull(message = "The filed employee could not be null")
    private EmployeeDTO employeeDTO;

    public MarkDTO(Mark mark) {
        this.id = mark.getId();
        this.entrance = mark.getEntrance();
        this.exit = mark.getExit();
        this.inconsistent = mark.getInconsistent();
        this.version = mark.getVersion();
    }
}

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
@Data()
@Schema(name = "Employee Form")
public class EmployeeFormDTO {

    private Long id;

    @NotNull(message = "The filed hour value could not be null")
    private Double hourValue;

    @NotNull(message = "The filed total output could not be null")
    private Double totalOutput;

    @NotNull(message = "The filed total income could not be null")
    private Double totalIncome;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    private Form form;
    
    @NotNull(message = "The filed employee could not be null")
    private Employee employee;

    public EmployeeFormDTO(EmployeeForm employeeForm) {
        this.id = employeeForm.getId();
        this.hourValue = employeeForm.getHourValue();
        this.totalIncome = employeeForm.getTotalIncome();
        this.totalOutput = employeeForm.getTotalOutput();
        this.version = employeeForm.getVersion();
    }

}

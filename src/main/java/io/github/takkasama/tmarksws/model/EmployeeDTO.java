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
@Schema(name = "Employee")
public class EmployeeDTO {

    private Long id;
    
    @NotNull(message = "The filed first name could not be null")
    @Size(max = 50, message = "The max Lenght is 50 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format first name is not valide, the valid format is Just Letters")
    private String firstName;

    @NotNull(message = "The filed last name could not be null")
    @Size(max = 100, message = "The max Lenght is 100 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format last name is not valide, the valid format is Just Letters")
    private String lastName;

    @NotNull(message = "The filed phone number could not be null")
    @Size(max = 50, message = "The max leght is of 50 characters")
    @Pattern(regexp = "^\\+?[1-9]\\d{6,14}$", message = "The phone number format is not avalible") 
    private String phoneNumber;

    @NotNull(message = "The filed email could not be null")
    @Size(max = 200, message = "The max leght is of 200 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "The email format is not valide")
    private String email;

    @NotNull(message = "The filed folio could not be null")
    @Size(max = 50, message = "The max leght is of 50 characters")
    @Pattern(regexp = "^[\\p{L}0-9]+$", message = "The folio format is not valide")
    private String folio;

    @NotNull(message = "The filed identification number could not be null")
    @Size(max = 20, message = "The max leght is of 50 characters")
    private String identificationNumber;
 
    @NotNull(message = "The filed identification type could not be null")
    @Size(max = 1, message = "The max leght is of 1 character")
    @Pattern(regexp = "P|C|D", message = "The identification type format is not valide")
    private String identificationType;

    @NotNull(message = "The filed status could not be null")
    private Boolean status;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed comercial Premise could not be null")
    private ComercialPremiseDTO comercialPremiseDTO;
    
    public EmployeeDTO(Employee employee){
        
        this.id = employee.getId();
        this.firstName = employee.getFirstName();
        this.lastName = employee.getLastName();
        this.email = employee.getEmail();
        this.phoneNumber = employee.getPhoneNumber();
        this.folio = employee.getFolio();
        this.identificationNumber = employee.getIdentificationNumber();
        this.identificationType = employee.getIdentificationType();
        this.status = employee.getStatus();
        this.version = employee.getVersion();
        
    }

}

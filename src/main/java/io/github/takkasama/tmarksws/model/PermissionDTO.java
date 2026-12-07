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
@Schema(name = "Permission")
public class PermissionDTO {

    private Long id;
    
    @NotNull(message = "The filed status could not be null")
    private Boolean status;

    @NotNull(message = "The filed name could not be null")
    @Size(max = 100, message = "The max Lenght is 100 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format name is not valide, the valid format is Just Letters")
    private String name;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed User could not be null")
    private UserDTO userDTO;
    
    public PermissionDTO(Permission permission){
        this.id = permission.getId();
        this.name  = permission.getName();
        this.version = permission.getVersion();
        this.status = permission.getStatus();
    }
}

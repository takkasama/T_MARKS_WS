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
@Schema(name = "Permission Access")
public class PermissionAccessDTO {

    private Long id;
    
    @NotNull(message = "The filed lecture could not be null")
    private Boolean lecture;
    
    @NotNull(message = "The filed save could not be null")
    private Boolean save;
    
    @NotNull(message = "The filed delete could not be null")
    private Boolean delete;
    
    @NotNull(message = "The filed update could not be null")
    private Boolean update;
    
    @NotNull(message = "The filed version could not be null")
    private Long version;
    
    @NotNull(message = "The filed permission could not be null")
    private PermissionDTO permissionDTO;

    public PermissionAccessDTO(PermissionAccess permissionAccess) {
        this.id = permissionAccess.getId();

        this.lecture = permissionAccess.getLecture();
        this.save = permissionAccess.getSave();
        this.delete = permissionAccess.getDelete();
        this.update = permissionAccess.getUpdate();

        this.version = permissionAccess.getVersion();
    }
}

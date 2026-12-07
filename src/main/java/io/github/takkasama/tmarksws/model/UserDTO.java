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
@Schema(name = "User")
public class UserDTO {

    private Long id;

    @NotNull(message = "The filed first name could not be null")
    @Size(max = 50, message = "The max Lenght is 50 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format first name is not valide, the valid format is Just Letters")
    private String firstName;

    @NotNull(message = "The filed last name could not be null")
    @Size(max = 100, message = "The max Lenght is 100 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format last name is not valide, the valid format is Just Letters")
    private String lastName;

    @NotNull(message = "The filed email could not be null")
    @Size(max = 200, message = "The max leght is of 200 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "The email format is not valide")
    private String email;

    @NotNull(message = "The filed user name could not be null")
    @Size(max = 100, message = "The max Lenght is 100 characters")
    @Pattern(regexp = "[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", message = "The format user name is not valide, the valid format is Just Letters")
    private String userName;

    @NotNull(message = "The filed last name could not be null")
    @Size(max = 60, message = "The max Lenght is 60 characters")
    private String password;

    @NotNull(message = "The filed administrator could not be null")
    private Boolean administrator;

    @NotNull(message = "The filed musth change passoword could not be null")
    private Boolean mustChangePassword;

    private String activationToken;

    @NotNull(message = "The filed version could not be null")
    private Long version;

    @NotNull(message = "The filed comercial premise could not be null")
    private ComercialPremiseDTO comercialPremiseDTO;

    public UserDTO(User user) {
        this.id = user.getId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.userName = user.getUserName();
        this.password = user.getPassword();
        this.administrator = user.getAdministrator();
        this.mustChangePassword = user.getMustChangePassword();
        this.activationToken = user.getActivationToken();

        this.version = user.getVersion();
    }

}

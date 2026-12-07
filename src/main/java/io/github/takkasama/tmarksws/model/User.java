/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.takkasama.tmarksws.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_USER", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "User.findAll", query = "SELECT u FROM User u"),
    @NamedQuery(name = "User.findByUsrId", query = "SELECT u FROM User u WHERE u.usrId = :usrId"),
    @NamedQuery(name = "User.findByUsrStatus", query = "SELECT u FROM User u WHERE u.usrStatus = :usrStatus"),
    @NamedQuery(name = "User.findByUsrFirstName", query = "SELECT u FROM User u WHERE u.usrFirstName = :usrFirstName"),
    @NamedQuery(name = "User.findByUsrLastName", query = "SELECT u FROM User u WHERE u.usrLastName = :usrLastName"),
    @NamedQuery(name = "User.findByUsrEmail", query = "SELECT u FROM User u WHERE u.usrEmail = :usrEmail"),
    @NamedQuery(name = "User.findByUsrUserName", query = "SELECT u FROM User u WHERE u.usrUserName = :usrUserName"),
    @NamedQuery(name = "User.findByUsrPassword", query = "SELECT u FROM User u WHERE u.usrPassword = :usrPassword"),
    @NamedQuery(name = "User.findByUsrAdministrator", query = "SELECT u FROM User u WHERE u.usrAdministrator = :usrAdministrator"),
    @NamedQuery(name = "User.findByUsrMustChangePassword", query = "SELECT u FROM User u WHERE u.usrMustChangePassword = :usrMustChangePassword"),
    @NamedQuery(name = "User.findByUsrActivationToken", query = "SELECT u FROM User u WHERE u.usrActivationToken = :usrActivationToken"),
    @NamedQuery(name = "User.findByUsrVersion", query = "SELECT u FROM User u WHERE u.usrVersion = :usrVersion")})
public class User implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_USER", sequenceName = "TMK_USER_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_USER")
    @Column(name = "USR_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "USR_STATUS")
    private String status;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "USR_FIRST_NAME")
    private String firstName;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "USR_LAST_NAME")
    private String lastName;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "USR_EMAIL")
    private String email;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "USR_USER_NAME")
    private String userName;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 60)
    @Column(name = "USR_PASSWORD")
    private String password;
    
    @Size(max = 1)
    @Column(name = "USR_ADMINISTRATOR")
    private String administrator;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "USR_MUST_CHANGE_PASSWORD")
    private String mustChangePassword;
    
    @Size(max = 512)
    @Column(name = "USR_ACTIVATION_TOKEN")
    private String activationToken;
    
    @Basic(optional = false)
    @Version
    @Column(name = "USR_VERSION")
    private Long version;

    @JoinColumn(name = "COP_ID", referencedColumnName = "COP_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private ComercialPremise comercialPremise;


    public User() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getStatus() {
        return status.equalsIgnoreCase("Y");
    }

    public void setStatus(Boolean status) {
        this.status = status ? "Y" : "N";
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getAdministrator() {
        return administrator.equalsIgnoreCase("Y");
    }

    public void setAdministrator(Boolean administrator) {
        this.administrator = administrator ? "Y" : "N";
    }

    public Boolean getMustChangePassword() {
        return mustChangePassword.equalsIgnoreCase("Y");
    }

    public void setMustChangePassword(Boolean mustChangePassword) {
        this.mustChangePassword = mustChangePassword ? "Y" : "N";
    }

    public String getActivationToken() {
        return activationToken;
    }

    public void setActivationToken(String activationToken) {
        this.activationToken = activationToken;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public ComercialPremise getComercialPremiseId() {
        return comercialPremise;
    }

    public void setComercialPremiseId(ComercialPremise comercialPremise) {
        this.comercialPremise = comercialPremise;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof User)) {
            return false;
        }
        User other = (User) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.User[ usrId=" + id + " ]";
    }

}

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
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_PERMISSION", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Permission.findAll", query = "SELECT p FROM Permission p"),
    @NamedQuery(name = "Permission.findByPmId", query = "SELECT p FROM Permission p WHERE p.pmId = :pmId"),
    @NamedQuery(name = "Permission.findByPmStatus", query = "SELECT p FROM Permission p WHERE p.pmStatus = :pmStatus"),
    @NamedQuery(name = "Permission.findByPmName", query = "SELECT p FROM Permission p WHERE p.pmName = :pmName"),
    @NamedQuery(name = "Permission.findByPmVersion", query = "SELECT p FROM Permission p WHERE p.pmVersion = :pmVersion")})
public class Permission implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_PERMISSION", sequenceName = "TMK_PERMISSION_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_PERMISSION")
    @Column(name = "PM_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "PM_STATUS")
    private String status;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "PM_NAME")
    private String name;
    
    @Basic(optional = false)
    @Version
    @Column(name = "PM_VERSION")
    private Long version;
    
    @OneToMany(mappedBy = "pmId", fetch = FetchType.LAZY)
    private List<PermissionAccess> permissionAccessList;
    
    @JoinColumn(name = "USR_ID", referencedColumnName = "USR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    public Permission() {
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }


    @XmlTransient
    public List<PermissionAccess> getPermissionAccessList() {
        return permissionAccessList;
    }

    public void setPermissionAccessList(List<PermissionAccess> permissionAccessList) {
        this.permissionAccessList = permissionAccessList;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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
        if (!(object instanceof Permission)) {
            return false;
        }
        Permission other = (Permission) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.Permission[ pmId=" + id + " ]";
    }

}

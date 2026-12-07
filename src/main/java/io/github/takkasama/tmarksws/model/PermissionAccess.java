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
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_PERMISSION_ACCESS", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PermissionAccess.findAll", query = "SELECT p FROM PermissionAccess p"),
    @NamedQuery(name = "PermissionAccess.findByPmaId", query = "SELECT p FROM PermissionAccess p WHERE p.pmaId = :pmaId"),
    @NamedQuery(name = "PermissionAccess.findByPmaLecture", query = "SELECT p FROM PermissionAccess p WHERE p.pmaLecture = :pmaLecture"),
    @NamedQuery(name = "PermissionAccess.findByPmaSave", query = "SELECT p FROM PermissionAccess p WHERE p.pmaSave = :pmaSave"),
    @NamedQuery(name = "PermissionAccess.findByPmaDelete", query = "SELECT p FROM PermissionAccess p WHERE p.pmaDelete = :pmaDelete"),
    @NamedQuery(name = "PermissionAccess.findByPmaUpdate", query = "SELECT p FROM PermissionAccess p WHERE p.pmaUpdate = :pmaUpdate"),
    @NamedQuery(name = "PermissionAccess.findByPmaVersion", query = "SELECT p FROM PermissionAccess p WHERE p.pmaVersion = :pmaVersion")})
public class PermissionAccess implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_PERMISSION_ACCESS", sequenceName = "TMK_PERMISSION_ACCESS_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_PERMISSION_ACCESS")
    @Column(name = "PMA_ID")
    private Long id;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "PMA_LECTURE")
    private String lecture;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "PMA_SAVE")
    private String save;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "PMA_DELETE")
    private String delete;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "PMA_UPDATE")
    private String update;

    @Basic(optional = false)
    @Version
    @Column(name = "PMA_VERSION")
    private Long version;

    @JoinColumn(name = "PM_ID", referencedColumnName = "PM_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Permission permission;

    public PermissionAccess() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getLecture() {
        return lecture.equalsIgnoreCase("Y");
    }

    public void setLecture(Boolean lecture) {
        this.lecture = lecture ? "Y" : "N";
    }

    public Boolean getSave() {
        return save.equalsIgnoreCase("Y");
    }

    public void setSave(Boolean save) {
        this.save = save ? "Y" : "N";
    }

    public Boolean getDelete() {
        return delete.equalsIgnoreCase("Y");
    }

    public void setDelete(Boolean delete) {
        this.delete = delete ? "Y" : "N";
    }

    public Boolean getUpdate() {
        return update.equalsIgnoreCase("Y");
    }

    public void setUpdate(Boolean update) {
        this.update = update ? "Y" : "N";
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Permission getPermission() {
        return permission;
    }

    public void setPermission(Permission permission) {
        this.permission = permission;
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
        if (!(object instanceof PermissionAccess)) {
            return false;
        }
        PermissionAccess other = (PermissionAccess) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.PermissionAccess[ pmaId=" + id + " ]";
    }

}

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
@Table(name = "TMK_TYPE_MOVEMENT", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TypeMovement.findAll", query = "SELECT t FROM TypeMovement t"),
    @NamedQuery(name = "TypeMovement.findByMvId", query = "SELECT t FROM TypeMovement t WHERE t.mvId = :mvId"),
    @NamedQuery(name = "TypeMovement.findByMvName", query = "SELECT t FROM TypeMovement t WHERE t.mvName = :mvName"),
    @NamedQuery(name = "TypeMovement.findByMvType", query = "SELECT t FROM TypeMovement t WHERE t.mvType = :mvType"),
    @NamedQuery(name = "TypeMovement.findByMvDescription", query = "SELECT t FROM TypeMovement t WHERE t.mvDescription = :mvDescription"),
    @NamedQuery(name = "TypeMovement.findByMvVersion", query = "SELECT t FROM TypeMovement t WHERE t.mvVersion = :mvVersion"),
    @NamedQuery(name = "TypeMovement.findByMId", query = "SELECT t FROM TypeMovement t WHERE t.mId = :mId")})
public class TypeMovement implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_MOVEMENT_TYPE", sequenceName = "TMK_MOVEMENT_TYPE_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_MOVEMENT_TYPE")
    @Column(name = "MV_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "MV_NAME")
    private String name;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "MV_TYPE")
    private String type;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "MV_DESCRIPTION")
    private String description;
    
    @Basic(optional = false)
    @Version
    @Column(name = "MV_VERSION")
    private Long version;
    
    @OneToMany(mappedBy = "mvId", fetch = FetchType.LAZY)
    private List<Movement> movementList;

    public TypeMovement() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id; 
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    @XmlTransient
    public List<Movement> getMovementList() {
        return movementList;
    }

    public void setMId(List<Movement> movementList) {
        this.movementList = movementList;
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
        if (!(object instanceof TypeMovement)) {
            return false;
        }
        TypeMovement other = (TypeMovement) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.TypeMovement[ mvId=" + id + " ]";
    }

}

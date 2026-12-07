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
@Table(name = "TMK_MOVEMENT", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Movement.findAll", query = "SELECT m FROM Movement m"),
    @NamedQuery(name = "Movement.findByMId", query = "SELECT m FROM Movement m WHERE m.mId = :mId"),
    @NamedQuery(name = "Movement.findByMAmount", query = "SELECT m FROM Movement m WHERE m.mAmount = :mAmount"),
    @NamedQuery(name = "Movement.findByMVersion", query = "SELECT m FROM Movement m WHERE m.mVersion = :mVersion")})
public class Movement implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_MOVEMENT", sequenceName = "TMK_MOVEMENT_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_MOVEMENT")
    @Column(name = "M_ID")
    private Long id;

    @Basic(optional = false)
    @NotNull
    @Column(name = "M_AMOUNT")
    private Double amount;

    @Basic(optional = false)
    @Version
    @Column(name = "M_VERSION")
    private Long version;

    @OneToMany(mappedBy = "mId", fetch = FetchType.LAZY)
    private List<EmployeeMovement> employeeMovementList;

    @JoinColumn(name = "MV_ID", referencedColumnName = "MV_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private TypeMovement typeMovement;

    public Movement() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    @XmlTransient
    public List<EmployeeMovement> getEmployeeMovementList() {
        return employeeMovementList;
    }

    public void setEmployeeMovementList(List<EmployeeMovement> employeeMovementList) {
        this.employeeMovementList = employeeMovementList;
    }

    public TypeMovement getTypeMovement() {
        return typeMovement;
    }

    public void setTypeMovement(TypeMovement typeMovement) {
        this.typeMovement = typeMovement;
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
        if (!(object instanceof Movement)) {
            return false;
        }
        Movement other = (Movement) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.Movement[ mId=" + id + " ]";
    }

}

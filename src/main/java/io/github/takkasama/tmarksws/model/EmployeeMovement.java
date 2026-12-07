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
@Table(name = "TMK_EMPLOYEE_MOVEMENT", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EmployeeMovement.findAll", query = "SELECT e FROM EmployeeMovement e"),
    @NamedQuery(name = "EmployeeMovement.findByEmvId", query = "SELECT e FROM EmployeeMovement e WHERE e.emvId = :emvId"),
    @NamedQuery(name = "EmployeeMovement.findByEmvStatus", query = "SELECT e FROM EmployeeMovement e WHERE e.emvStatus = :emvStatus"),
    @NamedQuery(name = "EmployeeMovement.findByEmvAmountCancel", query = "SELECT e FROM EmployeeMovement e WHERE e.emvAmountCancel = :emvAmountCancel"),
    @NamedQuery(name = "EmployeeMovement.findByEmvDescription", query = "SELECT e FROM EmployeeMovement e WHERE e.emvDescription = :emvDescription"),
    @NamedQuery(name = "EmployeeMovement.findByEmvVersion", query = "SELECT e FROM EmployeeMovement e WHERE e.emvVersion = :emvVersion")})
public class EmployeeMovement implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_EMPLOYEE_MOVEMENT", sequenceName = "TMK_EMPLOYEE_MOVEMENT_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_EMPLOYEE_MOVEMENT")
    @Column(name = "EMV_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "EMV_STATUS")
    private String status;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "EMV_AMOUNT_CANCEL")
    private Double amountCancel;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "EMV_DESCRIPTION")
    private String description;
    
    @Basic(optional = false)
    @Version
    @Column(name = "EMV_VERSION")
    private Long version;
    
    @JoinColumn(name = "EM_ID", referencedColumnName = "EM_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employee;
    
    @JoinColumn(name = "M_ID", referencedColumnName = "M_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Movement movement;
    

    public EmployeeMovement() {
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

    public Double getAmountCancel() {
        return amountCancel;
    }

    public void setAmountCancel(Double amountCancel) {
        this.amountCancel = amountCancel;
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

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Movement getMovement() {
        return movement;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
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
        if (!(object instanceof EmployeeMovement)) {
            return false;
        }
        EmployeeMovement other = (EmployeeMovement) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.EmployeeMovement[ emvId=" + id + " ]";
    }
    
}

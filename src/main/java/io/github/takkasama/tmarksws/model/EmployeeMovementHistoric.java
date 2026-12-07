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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_EMPLOYEE_MOVEMENT_HISTORIC", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EmployeeMovementHistoric.findAll", query = "SELECT e FROM EmployeeMovementHistoric e"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhId", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhId = :emvhId"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhDate", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhDate = :emvhDate"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhAmount", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhAmount = :emvhAmount"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhDescription", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhDescription = :emvhDescription"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhMovementType", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhMovementType = :emvhMovementType"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhMovementName", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhMovementName = :emvhMovementName"),
    @NamedQuery(name = "EmployeeMovementHistoric.findByEmvhVersion", query = "SELECT e FROM EmployeeMovementHistoric e WHERE e.emvhVersion = :emvhVersion")})
public class EmployeeMovementHistoric implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_EMPLOYEE_MOVEMENT_HISTORIC", sequenceName = "TMK_EMPLOYEE_MOVEMENT_HISTORIC_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_EMPLOYEE_MOVEMENT_HISTORIC")
    @Column(name = "EMVH_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "EMVH_DATE")
    private LocalDate date;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "EMVH_AMOUNT")
    private Double amount;
    
    @Size(max = 200)
    @Column(name = "EMVH_DESCRIPTION")
    private String description;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "EMVH_MOVEMENT_TYPE")
    private String movementType;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "EMVH_MOVEMENT_NAME")
    private String movementName;
    
    @Basic(optional = false)
    @Version
    @Column(name = "EMVH_VERSION")
    private Long version;
    
    @JoinColumn(name = "EM_ID", referencedColumnName = "EM_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employee;

    public EmployeeMovementHistoric() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public String getMovementName() {
        return movementName;
    }

    public void setMovementName(String movementName) {
        this.movementName = movementName;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EmployeeMovementHistoric)) {
            return false;
        }
        EmployeeMovementHistoric other = (EmployeeMovementHistoric) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
            return true;
        }

        @Override
        public String toString
        
            () {
        return "io.github.takkasama.tmarksws.model.EmployeeMovementHistoric[ emvhId=" + id + " ]";
        }

    }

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
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_EMPLOYEE_FORM", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EmployeeForm.findAll", query = "SELECT e FROM EmployeeForm e"),
    @NamedQuery(name = "EmployeeForm.findByEmfId", query = "SELECT e FROM EmployeeForm e WHERE e.emfId = :emfId"),
    @NamedQuery(name = "EmployeeForm.findByEmfHourValue", query = "SELECT e FROM EmployeeForm e WHERE e.emfHourValue = :emfHourValue"),
    @NamedQuery(name = "EmployeeForm.findByEmfTotalOutput", query = "SELECT e FROM EmployeeForm e WHERE e.emfTotalOutput = :emfTotalOutput"),
    @NamedQuery(name = "EmployeeForm.findByAmfTotalIncome", query = "SELECT e FROM EmployeeForm e WHERE e.amfTotalIncome = :amfTotalIncome"),
    @NamedQuery(name = "EmployeeForm.findByEmfVersion", query = "SELECT e FROM EmployeeForm e WHERE e.emfVersion = :emfVersion")})
public class EmployeeForm implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_EMPLOYEE_FORM", sequenceName = "TMK_EMPLOYEE_FORM_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_EMPLOYEE_FORM")
    @Column(name = "EMF_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "EMF_HOUR_VALUE")
    private Double hourValue;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "EMF_TOTAL_OUTPUT")
    private Double totalOutput;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "AMF_TOTAL_INCOME")
    private Double totalIncome;
    
    @Basic(optional = false)
    @Version
    @Column(name = "EMF_VERSION")
    private Long version;
    
    @JoinColumn(name = "EM_ID", referencedColumnName = "EM_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employee;
    
    @JoinColumn(name = "FRM_ID", referencedColumnName = "FRM_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Form form;

    public EmployeeForm() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getHourValue() {
        return hourValue;
    }

    public void setHourValue(Double hourValue) {
        this.hourValue = hourValue;
    }

    public Double getTotalOutput() {
        return totalOutput;
    }

    public void setTotalOutput(Double totalOutput) {
        this.totalOutput = totalOutput;
    }

    public Double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(Double totalIncome) {
        this.totalIncome = totalIncome;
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

    public Form getForm() {
        return form;
    }

    public void setForm(Form form) {
        this.form = form;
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
        if (!(object instanceof EmployeeForm)) {
            return false;
        }
        EmployeeForm other = (EmployeeForm) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.EmployeeForm[ emfId=" + id + " ]";
    }

}

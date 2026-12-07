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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_FORM", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Form.findAll", query = "SELECT f FROM Form f"),
    @NamedQuery(name = "Form.findByFrmId", query = "SELECT f FROM Form f WHERE f.frmId = :frmId"),
    @NamedQuery(name = "Form.findByFrmCreatedDate", query = "SELECT f FROM Form f WHERE f.frmCreatedDate = :frmCreatedDate"),
    @NamedQuery(name = "Form.findByFrmDescription", query = "SELECT f FROM Form f WHERE f.frmDescription = :frmDescription"),
    @NamedQuery(name = "Form.findByFrmVersion", query = "SELECT f FROM Form f WHERE f.frmVersion = :frmVersion")})
public class Form implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_FORM", sequenceName = "TMK_FORM_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_FORM")
    @Column(name = "FRM_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "FRM_CREATED_DATE")
    private LocalDate createdDate;
    
    @Size(max = 300)
    @Column(name = "FRM_DESCRIPTION")
    private String description;
    
    @Basic(optional = false)
    @Version
    @Column(name = "FRM_VERSION")
    private Long version;
    
    @JoinColumn(name = "COP_ID", referencedColumnName = "COP_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private ComercialPremise comercialPremise;
    
    @OneToMany(mappedBy = "frmId", fetch = FetchType.LAZY)
    private List<EmployeeForm> employeeFormList;

    public Form() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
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

    public ComercialPremise getComercialPremise() {
        return comercialPremise;
    }

    public void setComercialPremise(ComercialPremise comercialPremise) {
        this.comercialPremise = comercialPremise;
    }

    @XmlTransient
    public List<EmployeeForm> getEmployeeFormList() {
        return employeeFormList;
    }

    public void setEmployeeFormList(List<EmployeeForm> employeeFormList) {
        this.employeeFormList = employeeFormList;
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
        if (!(object instanceof Form)) {
            return false;
        }
        Form other = (Form) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.Form[ frmId=" + id + " ]";
    }
    
}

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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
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
@Table(name = "TMK_FORM_SETTING", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FormSetting.findAll", query = "SELECT f FROM FormSetting f"),
    @NamedQuery(name = "FormSetting.findByFrsId", query = "SELECT f FROM FormSetting f WHERE f.frsId = :frsId"),
    @NamedQuery(name = "FormSetting.findByFrsTimePeriod", query = "SELECT f FROM FormSetting f WHERE f.frsTimePeriod = :frsTimePeriod"),
    @NamedQuery(name = "FormSetting.findByFrsLastForm", query = "SELECT f FROM FormSetting f WHERE f.frsLastForm = :frsLastForm"),
    @NamedQuery(name = "FormSetting.findByFrsVersion", query = "SELECT f FROM FormSetting f WHERE f.frsVersion = :frsVersion")})
public class FormSetting implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_FORM", sequenceName = "TMK_FORM_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_FORM")
    @Column(name = "FRS_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "FRS_TIME_PERIOD")
    private String timePeriod;
    
    @Column(name = "FRS_LAST_FORM")
    private LocalDate lastForm;
    
    @Basic(optional = false)
    @Version
    @Column(name = "FRS_VERSION")
    private Long version;
    
    @JoinColumn(name = "COP_ID", referencedColumnName = "COP_ID")
    @OneToOne(fetch = FetchType.LAZY)
    private ComercialPremise comercialPremise;

    public FormSetting() {
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTimePeriod() {
        return timePeriod;
    }

    public void setTimePeriod(String timePeriod) {
        this.timePeriod = timePeriod;
    }

    public LocalDate getLastForm() {
        return lastForm;
    }

    public void setLastForm(LocalDate lastForm) {
        this.lastForm = lastForm;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FormSetting)) {
            return false;
        }
        FormSetting other = (FormSetting) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.FormSetting[ frsId=" + id + " ]";
    }
    
}

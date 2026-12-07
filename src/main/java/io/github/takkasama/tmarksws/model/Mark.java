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
@Table(name = "TMK_MARK", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Mark.findAll", query = "SELECT m FROM Mark m"),
    @NamedQuery(name = "Mark.findByMkId", query = "SELECT m FROM Mark m WHERE m.mkId = :mkId"),
    @NamedQuery(name = "Mark.findByMkEntrance", query = "SELECT m FROM Mark m WHERE m.mkEntrance = :mkEntrance"),
    @NamedQuery(name = "Mark.findByMkExit", query = "SELECT m FROM Mark m WHERE m.mkExit = :mkExit"),
    @NamedQuery(name = "Mark.findByMkInconsistent", query = "SELECT m FROM Mark m WHERE m.mkInconsistent = :mkInconsistent"),
    @NamedQuery(name = "Mark.findByMkObservations", query = "SELECT m FROM Mark m WHERE m.mkObservations = :mkObservations"),
    @NamedQuery(name = "Mark.findByMkVersion", query = "SELECT m FROM Mark m WHERE m.mkVersion = :mkVersion")})
public class Mark implements Serializable {
 
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_MARK", sequenceName = "TMK_MARK_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_MARK")
    @Column(name = "MK_ID")
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "MK_ENTRANCE")
    private LocalDate entrance;
    
    @Column(name = "MK_EXIT")
    private LocalDate exit;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "MK_INCONSISTENT")
    private char inconsistent;
    
    @Size(max = 200)
    @Column(name = "MK_OBSERVATIONS")
    private String observations;
    
    @Basic(optional = false)
    @Version
    @Column(name = "MK_VERSION")
    private Long version;
    
    @JoinColumn(name = "EM_ID", referencedColumnName = "EM_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employee;

    public Mark() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getEntrance() {
        return entrance;
    }

    public void setEntrance(LocalDate entrance) {
        this.entrance = entrance;
    }

    public LocalDate getExit() {
        return exit;
    }

    public void setExit(LocalDate exit) {
        this.exit = exit;
    }

    public Boolean getInconsistent() {
        return inconsistent == 'Y';
    }

    public void setInconsistent(Boolean inconsistent) {
        this.inconsistent = inconsistent ? 'Y' : 'N';
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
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
        if (!(object instanceof Mark)) {
            return false;
        }
        Mark other = (Mark) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.Mark[ mkId=" + id + " ]";
    }

}

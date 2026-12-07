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
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author takkasama
 */
@Entity
@Table(name = "TMK_COMERCIAL_PREMISE", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ComercialPremise.findAll", query = "SELECT c FROM ComercialPremise c"),
    @NamedQuery(name = "ComercialPremise.findByCopId", query = "SELECT c FROM ComercialPremise c WHERE c.copId = :copId"),
    @NamedQuery(name = "ComercialPremise.findByCopName", query = "SELECT c FROM ComercialPremise c WHERE c.copName = :copName"),
    @NamedQuery(name = "ComercialPremise.findByCopEmail", query = "SELECT c FROM ComercialPremise c WHERE c.copEmail = :copEmail"),
    @NamedQuery(name = "ComercialPremise.findByCopVersion", query = "SELECT c FROM ComercialPremise c WHERE c.copVersion = :copVersion")})
public class ComercialPremise implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_COMERCIAL_PREMISE", sequenceName = "TMK_COMERCIAL_PREMISE_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_COMERCIAL_PREMISE")
    @Column(name = "COP_ID")
    private Long id;

    @Lob
    @Column(name = "COP_LOGO")
    private byte[] logo;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "COP_NAME")
    private String name;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "COP_EMAIL")
    private String email;

    @Basic(optional = false)
    @Version
    @Column(name = "COP_VERSION")
    private Long version;

    @OneToMany(mappedBy = "copId", fetch = FetchType.LAZY)
    private List<Form> formList;

    @OneToOne(mappedBy = "copId", fetch = FetchType.LAZY)
    private FormSetting formSetting;

    @OneToMany(mappedBy = "copId", fetch = FetchType.LAZY)
    private List<User> userList;

    @OneToMany(mappedBy = "copId", fetch = FetchType.LAZY)
    private List<Employee> employeeList;

    public ComercialPremise() {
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public byte[] getLogo() {
        return logo;
    }

    public void setLogo(byte[] logo) {
        this.logo = logo;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    @XmlTransient
    public List<Form> getFormList() {
        return formList;
    }

    public void setFormList(List<Form> formList) {
        this.formList = formList;
    }

    public FormSetting getFormSetting() {
        return formSetting;
    }

    public void setFormSetting(FormSetting formSetting) {
        this.formSetting = formSetting;
    }

    @XmlTransient
    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    @XmlTransient
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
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
        if (!(object instanceof ComercialPremise)) {
            return false;
        }
        ComercialPremise other = (ComercialPremise) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.ComercialPremise[ copId=" + id + " ]";
    }

}

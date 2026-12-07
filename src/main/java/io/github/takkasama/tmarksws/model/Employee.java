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
@Table(name = "TMK_EMPLOYEE", schema = "tmark")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Employee.findAll", query = "SELECT e FROM Employee e"),
    @NamedQuery(name = "Employee.findByEmId", query = "SELECT e FROM Employee e WHERE e.emId = :emId"),
    @NamedQuery(name = "Employee.findByEmFirstName", query = "SELECT e FROM Employee e WHERE e.emFirstName = :emFirstName"),
    @NamedQuery(name = "Employee.findByEmLastName", query = "SELECT e FROM Employee e WHERE e.emLastName = :emLastName"),
    @NamedQuery(name = "Employee.findByEmPhoneNumber", query = "SELECT e FROM Employee e WHERE e.emPhoneNumber = :emPhoneNumber"),
    @NamedQuery(name = "Employee.findByEmEmail", query = "SELECT e FROM Employee e WHERE e.emEmail = :emEmail"),
    @NamedQuery(name = "Employee.findByEmFolio", query = "SELECT e FROM Employee e WHERE e.emFolio = :emFolio"),
    @NamedQuery(name = "Employee.findByEmIdentifcationNumber", query = "SELECT e FROM Employee e WHERE e.emIdentifcationNumber = :emIdentifcationNumber"),
    @NamedQuery(name = "Employee.findByEmIdentificationType", query = "SELECT e FROM Employee e WHERE e.emIdentificationType = :emIdentificationType"),
    @NamedQuery(name = "Employee.findByEmVersion", query = "SELECT e FROM Employee e WHERE e.emVersion = :emVersion")})
public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "TMK_SEQUENCE_GENERATOR_EMPLOYEE", sequenceName = "TMK_EMPLOYEE_SQ01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TMK_SEQUENCE_GENERATOR_EMPLOYEE")
    @Column(name = "EM_ID")
    private Long id;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "EM_FIRST_NAME")
    private String firstName;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "EM_LAST_NAME")
    private String lastName;

    @Size(max = 50)
    @Column(name = "EM_PHONE_NUMBER")
    private String phoneNumber;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "EM_EMAIL")
    private String email;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "EM_FOLIO")
    private String folio;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "EM_IDENTIFCATION_NUMBER")
    private String identificationNumber;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "EM_IDENTIFICATION_TYPE")
    private String identificationType;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "EM_STATUS")
    private String status;
    
    @Basic(optional = false)
    @Version
    @Column(name = "EM_VERSION")
    private Long version;

    @OneToMany(mappedBy = "emId", fetch = FetchType.LAZY)
    private List<Mark> markList;

    @OneToMany(mappedBy = "emId", fetch = FetchType.LAZY)
    private List<EmployeeMovement> employeeMovementList;

    @OneToMany(mappedBy = "emId", fetch = FetchType.LAZY)
    private List<EmployeeForm> employeeFormList;

    @OneToMany(mappedBy = "emId", fetch = FetchType.LAZY)
    private List<EmployeeMovementHistoric> employeeMovementHistoricList;

    @JoinColumn(name = "COP_ID", referencedColumnName = "COP_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private ComercialPremise comercialPremise;

    public Employee() {
    }
    
    public Employee(EmployeeDTO employeeDTO){
        this.id = employeeDTO.getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long emId) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public String getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public Boolean getStatus() {
        return status.equalsIgnoreCase("Y");
    }

    public void setStatus(Boolean status) {
        this.status = status ? "Y" : "N";
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    @XmlTransient
    public List<Mark> getMarkList() {
        return markList;
    }

    public void setMarkList(List<Mark> markList) {
        this.markList = markList;
    }

    @XmlTransient
    public List<EmployeeMovement> getEmployeeMovementList() {
        return employeeMovementList;
    }

    public void setEmployeeMovementList(List<EmployeeMovement> employeeMovementList) {
        this.employeeMovementList = employeeMovementList;
    }

    @XmlTransient
    public List<EmployeeForm> getEmployeeFormList() {
        return employeeFormList;
    }

    public void setEmployeeFormList(List<EmployeeForm> employeeFormList) {
        this.employeeFormList = employeeFormList;
    }

    @XmlTransient
    public List<EmployeeMovementHistoric> getEmployeeMovementHistoricList() {
        return employeeMovementHistoricList;
    }

    public void setEmployeeMovementHistoricList(List<EmployeeMovementHistoric> employeeMovementHistoricList) {
        this.employeeMovementHistoricList = employeeMovementHistoricList;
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
        if (!(object instanceof Employee)) {
            return false;
        }
        Employee other = (Employee) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "io.github.takkasama.tmarksws.model.Employee[ emId=" + id + " ]";
    }

}

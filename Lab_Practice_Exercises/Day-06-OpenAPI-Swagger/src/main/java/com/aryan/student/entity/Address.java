package com.aryan.student.entity;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name = "address")
public class Address {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long addressId;
    private String city; private String state; private String pincode;
    @OneToOne(mappedBy = "address") @JsonIgnore private Student student;
    public Address() { }
    public Long getAddressId() { return addressId; } public void setAddressId(Long id) { this.addressId = id; }
    public String getCity() { return city; } public void setCity(String city) { this.city = city; }
    public String getState() { return state; } public void setState(String state) { this.state = state; }
    public String getPincode() { return pincode; } public void setPincode(String pincode) { this.pincode = pincode; }
    public Student getStudent() { return student; } public void setStudent(Student student) { this.student = student; }
}

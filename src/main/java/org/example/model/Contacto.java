package org.example.model;

/**
 * Representa un contacto dentro del sistema.
 */
public class Contacto {
    private Integer contactID;
    private String name;
    private String name1;
    private String email;
    private String postalZip;
    private String address;

    public Contacto(Integer contactID, String name, String name1, String email, String postalZip, String address) {
        this.contactID = contactID;
        this.name = name;
        this.name1 = name1;
        this.email = email;
        this.postalZip = postalZip;
        this.address = address;
    }

    public Integer getContactID() {
        return contactID;
    }

    public void setContactID(Integer contactID) {
        this.contactID = contactID;
    }

    public String getName1() {
        return name1;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }

    public String getPostalZip() {
        return postalZip;
    }

    public void setPostalZip(String postalZip) {
        this.postalZip = postalZip;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Contacto{" +
                "contactID=" + contactID +
                ", name='" + name + '\'' +
                ", name1='" + name1 + '\'' +
                ", email='" + email + '\'' +
                ", postalZip='" + postalZip + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
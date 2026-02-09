package br.com.joaodev.contacts;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

public class Organization extends Record implements Serializable {
    private static final long serialVersionUID = 1L;
    private String organizationName;
    private String address;

    public Organization(String name, String address, String number) {
        super(number);
        this.isPerson = false;
        this.organizationName = name;
        this.address = address;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String name) {
        this.organizationName = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getDisplayName() {
        return organizationName;
    }

    @Override
    public List<String> getEditableFields() {
        return Arrays.asList("name", "address", "number");
    }

    @Override
    public void setField(String field, String value) {
        switch (field.toLowerCase()) {
            case "name":
                setOrganizationName(value);
                break;
            case "address":
                setAddress(value);
                break;
            case "number":
                setPhoneNumber(value);
                break;
        }
    }

    @Override
    public String getField(String field) {
        switch (field.toLowerCase()) {
            case "name":
                return getOrganizationName();
            case "address":
                return getAddress();
            case "number":
                return hasNumber() ? getPhoneNumber() : "[no number]";
            default:
                return "";
        }
    }

    @Override
    public String getSearchableString() {
        return getOrganizationName() + " " + getAddress() + " " + getPhoneNumber();
    }
}

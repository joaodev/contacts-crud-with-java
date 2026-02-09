package br.com.joaodev.contacts;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Person extends Record implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String surname;
    private LocalDate birthDate;
    private Character gender;

    public Person(String name, String surname, String birth, String gender, String number) {
        super(number);
        this.isPerson = true;
        this.name = name;
        this.surname = surname;
        setBirthDate(birth);
        setGender(gender);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birth) {
        if (birth == null || birth.trim().isEmpty()) {
            this.birthDate = null;
        } else {
            try {
                this.birthDate = LocalDate.parse(birth);
            } catch (Exception e) {
                System.out.println("Bad birth date!");
                this.birthDate = null;
            }
        }
    }

    public Character getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) {
            this.gender = null;
        } else if (gender.trim().equalsIgnoreCase("M") || gender.trim().equalsIgnoreCase("F")) {
            this.gender = gender.trim().toUpperCase().charAt(0);
        } else {
            System.out.println("Bad gender!");
            this.gender = null;
        }
    }

    @Override
    public String getDisplayName() {
        return name + " " + surname;
    }

    @Override
    public List<String> getEditableFields() {
        return Arrays.asList("name", "surname", "birth", "gender", "number");
    }

    @Override
    public void setField(String field, String value) {
        switch (field.toLowerCase()) {
            case "name":
                setName(value);
                break;
            case "surname":
                setSurname(value);
                break;
            case "birth":
                setBirthDate(value);
                break;
            case "gender":
                setGender(value);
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
                return getName();
            case "surname":
                return getSurname();
            case "birth":
                return getBirthDate() == null ? "[no data]" : getBirthDate().toString();
            case "gender":
                return getGender() == null ? "[no data]" : getGender().toString();
            case "number":
                return hasNumber() ? getPhoneNumber() : "[no number]";
            default:
                return "";
        }
    }

    @Override
    public String getSearchableString() {
        return getName() + " " + getSurname() + " " +
               (getBirthDate() != null ? getBirthDate().toString() : "") + " " +
               (getGender() != null ? getGender().toString() : "") + " " +
               getPhoneNumber();
    }
}

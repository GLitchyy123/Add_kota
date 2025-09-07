package edu.uph.m23si2.pertamaapp.model;

public class Kota {
    private String code;
    private String name;

    // Getter
    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    // Setter
    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Untuk menampilkan nama kota di Spinner
    @Override
    public String toString() {
        return name;
    }
}

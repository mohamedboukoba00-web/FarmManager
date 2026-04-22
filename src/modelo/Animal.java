package modelo;

import java.time.LocalDate;

public class Animal {
    private int id;
    private String numeroCrotal;
    private String especie;
    private String raza;
    private LocalDate fechaNacimiento;
    private double pesoKg;
    private String estadoSalud;
    private String proposito;
    private Integer corralId;

    // Constructor vacío
    public Animal() {}

    // Constructor con parámetros
    public Animal(String numeroCrotal, String especie, String raza, 
                  LocalDate fechaNacimiento, double pesoKg, 
                  String estadoSalud, String proposito, Integer corralId) {
        this.numeroCrotal = numeroCrotal;
        this.especie = especie;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.pesoKg = pesoKg;
        this.estadoSalud = estadoSalud;
        this.proposito = proposito;
        this.corralId = corralId;
    }

    // Constructor con ID
    public Animal(int id, String numeroCrotal, String especie, String raza, 
                  LocalDate fechaNacimiento, double pesoKg, 
                  String estadoSalud, String proposito, Integer corralId) {
        this.id = id;
        this.numeroCrotal = numeroCrotal;
        this.especie = especie;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.pesoKg = pesoKg;
        this.estadoSalud = estadoSalud;
        this.proposito = proposito;
        this.corralId = corralId;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumeroCrotal() {
        return numeroCrotal;
    }

    public void setNumeroCrotal(String numeroCrotal) {
        this.numeroCrotal = numeroCrotal;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getEstadoSalud() {
        return estadoSalud;
    }

    public void setEstadoSalud(String estadoSalud) {
        this.estadoSalud = estadoSalud;
    }

    public String getProposito() {
        return proposito;
    }

    public void setProposito(String proposito) {
        this.proposito = proposito;
    }

    public Integer getCorralId() {
        return corralId;
    }

    public void setCorralId(Integer corralId) {
        this.corralId = corralId;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "id=" + id +
                ", numeroCrotal='" + numeroCrotal + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", pesoKg=" + pesoKg +
                ", estadoSalud='" + estadoSalud + '\'' +
                ", proposito='" + proposito + '\'' +
                ", corralId=" + corralId +
                '}';
    }
}
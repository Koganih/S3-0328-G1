package models;

import java.time.LocalDate;

public class Persona {
    /**
     * Atributos: Nombres, Apellidos
     * fecha de nacimiento, sexo
     */

    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private boolean sexo;

    /**
     * Constructor
     */
    public Persona() {
    }

    public Persona(String apellidos, String nombres, LocalDate fechaNacimiento, boolean sexo) {
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
    }

    /**
     * Getters y setters
     */
    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public boolean isSexo() {
        return sexo;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setSexo(boolean sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", sexo=" + sexo +
                '}';
    }
}

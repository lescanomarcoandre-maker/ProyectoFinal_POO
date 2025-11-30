package modelo;

import java.io.Serializable;
import java.util.ArrayList;


public class Profesor extends Persona implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private String codigoProfesor;
    private int gradoP;       // Nuevo atributo
    private String seccionP;  // Nuevo atributo

    public Profesor() {
        super();
    }
    
    // Atributo
    private ArrayList<String> cursos;
    
    // Getter
    public ArrayList<String> getCursos() {
        return cursos;
    }
    
    public Profesor(String codigo, String nombre, String apellido, String dni, int grado, String seccion) {
        super(nombre, apellido, dni);
        this.codigoProfesor = codigo;  //  asignar 'codigo' al atributo
        this.gradoP = grado;           //  asignar 'grado' al atributo
        this.seccionP = seccion;       //  asignar 'seccion' al atributo

        cursos = new ArrayList<>();
        cursos.add("Matemática");
        cursos.add("Comunicación");
        cursos.add("Personal Social");
        cursos.add("Ciencia y Tecnología");
        cursos.add("Religión");
    }

    // Getters y setters
    public String getCodigoProfesor() {
        return codigoProfesor;
    }

    public void setCodigoProfesor(String codigoProfesor) {
        this.codigoProfesor = codigoProfesor;
    }

    public int getGradoP() {
        return gradoP;
    }

    public void setGradoP(int gradoP) {
        this.gradoP = gradoP;
    }

    public String getSeccionP() {
        return seccionP;
    }

    public void setSeccionP(String seccionP) {
        this.seccionP = seccionP;
    }
}

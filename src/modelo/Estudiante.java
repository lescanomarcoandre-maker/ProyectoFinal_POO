package modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Estudiante extends Persona implements Serializable{
    
    private static final long serialVersionUID = 1L;

    private String codigo;
    private String seccion;
    private Bimestre[] bimestres;
    private int grado;
    private ArrayList<Asistencia> asistencias;

    public Estudiante(){
        this.bimestres = new Bimestre[4];
        for(int i=0; i<4; i++){
            bimestres[i] = new Bimestre();
        }
        this.asistencias = new ArrayList<>();
    }

    public Estudiante(String nombre, String apellido, String dni, String codigo, String seccion){

        super(nombre, apellido, dni);
        this.codigo = codigo;
        this.seccion = seccion;

        this.bimestres = new Bimestre[4];
        for(int i=0; i<4; i++){
            bimestres[i] = new Bimestre();
        }

        this.asistencias = new ArrayList<>();
    }
    
    public String getCodigo(){ return codigo; }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public int getGrado(){ return grado; }
    
    public void setGrado(int grado) {
        this.grado = grado;
    }
    
    public String getSeccion(){ return seccion; }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public ArrayList<Asistencia> getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(ArrayList<Asistencia> asistencias) {
        this.asistencias = asistencias;
    }
    
    public Bimestre getBimestre(int n){
        return bimestres[n-1];
    }
    
    public void setBimestre(int n, Bimestre b){
        this.bimestres[n-1] = b;
    }
        
    public void agregarAsistencia(Asistencia a){
        asistencias.add(a);
    }
}

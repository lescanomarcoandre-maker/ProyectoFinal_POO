package modelo;

import java.io.Serializable;

public class NotaBimestre implements Serializable{
    
    private static final long serialVersionUID = 1L;

    private String codigoEst;   // Código del estudiante
    private int grado;          // grado del estudiante
    private String seccion;     // sección
    private String curso;       // curso
    private int bimestre;       // 1,2,3,4
    private Bimestre notas;     // LAS NOTAS

    public NotaBimestre(String codigoEst, int grado, String seccion,
                        String curso, int bimestre, Bimestre notas) {
        this.codigoEst = codigoEst;
        this.grado = grado;
        this.seccion = seccion;
        this.curso = curso;
        this.bimestre = bimestre;
        this.notas = notas;
    }

    public String getCodigoEst(){ return codigoEst; }
    public int getGrado(){ return grado; }
    public String getSeccion(){ return seccion; }
    public String getCurso(){ return curso; }
    public int getBimestre(){ return bimestre; }
    public Bimestre getNotas(){ return notas; }
}

package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Bimestre {

    // notas
    public static class NotasPorCurso implements Serializable{
        
        private static final long serialVersionUID = 1L;
        
        private double[] ts = new double[4];
        private double pc1;
        private double pc2;
        private double ef;
        private double prom;

        public double[] getTS() { return ts; }
        public void setTS(double[] ts) { this.ts = ts; }

        public double getPC1() { return pc1; }
        public void setPC1(double pc1) { this.pc1 = pc1; }

        public double getPC2() { return pc2; }
        public void setPC2(double pc2) { this.pc2 = pc2; }

        public double getEF() { return ef; }
        public void setEF(double ef) { this.ef = ef; }

        public double getPromedio() { return prom; }

        public void calcularPromedio() {
            prom = (ts[0] + pc1 + pc2 + ef) / 4.0;
        }
    }

    // asistencia
    public class AsistenciasPorCurso {

        private ArrayList<String> fechas;
        private ArrayList<Boolean> presentes;

        public AsistenciasPorCurso(){
            fechas = new ArrayList<>();
            presentes = new ArrayList<>();
        }

        public void registrar(String fecha, boolean presente){
            fechas.add(fecha);
            presentes.add(presente);
        }

        public ArrayList<String> getFechas(){ return fechas; }
        public ArrayList<Boolean> getPresentes(){ return presentes; }
    }

    // mapas
    private HashMap<String, NotasPorCurso> cursos = new HashMap<>();
    private HashMap<String, AsistenciasPorCurso> asistenciasCursos;

    // constructor
    public Bimestre() {
        asistenciasCursos = new HashMap<>();
    }

    // métodos
    public NotasPorCurso getNotas(String curso) {
        return cursos.computeIfAbsent(curso, c -> new NotasPorCurso());
    }

    public AsistenciasPorCurso getAsistenciaCurso(String curso) {
        return asistenciasCursos.computeIfAbsent(curso, c -> new AsistenciasPorCurso());
    }
}

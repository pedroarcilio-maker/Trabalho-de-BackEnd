package CadastramentoEscolar;

import java.util.Date;

public class Professor extends Usuario {

    private String siape;
    private double cargaHoraria;

    public Professor(String nome, String cpf,
                     Date dataNascimento,
                     String siape,
                     double cargaHoraria) {

        super(nome, cpf, dataNascimento);
        this.siape = siape;
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {

        return super.toString() +
               "SIAPE: " + siape +
               "Carga Horária: " + cargaHoraria;
    }

    public String getSiape() {
        return siape;
    }

    public void setSiape(String siape) {
        this.siape = siape;
    }

    public double getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(double cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}
package CadastramentoEscolar;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Usuario {

    private String nome;
    private String cpf;
    private Date dataNascimento;

    public Usuario(String nome, String cpf, Date dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {

        SimpleDateFormat sdf =
            new SimpleDateFormat("dd/MM/yyyy");

        return "Nome: " + nome +
               "\nCPF: " + cpf +
               "\nData de nascimento: " +
               sdf.format(dataNascimento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
	
	
	

	
	


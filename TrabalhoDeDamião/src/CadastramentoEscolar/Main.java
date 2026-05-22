package CadastramentoEscolar;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Usuario> lista = new ArrayList<>();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        int op;

        do {

            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Editar Usuário");
            System.out.println("3 - Listar Usuários");
            System.out.println("4 - Remover Usuário");
            System.out.println("5 - Sair");
            System.out.print("Opção: ");

            op = scanner.nextInt();
            scanner.nextLine();

            switch (op) {

                case 1:

                    System.out.println("1 - Professor");
                    System.out.println("2 - Aluno");
                    System.out.print("Tipo: ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    
                    boolean cpfExiste = false;

                    for (Usuario u : lista) {
                        if (u.getCpf().equals(cpf)) {
                            cpfExiste = true;
                            break;
                        }
                    }

                    if (cpfExiste) {
                        System.out.println("CPF já cadastrado!");
                        break;
                    }

                    System.out.print("Data de nascimento (dd/MM/yyyy): ");

                    Date data;

                    try {
                        data = sdf.parse(scanner.nextLine());
                    } catch (ParseException e) {
                        System.out.println("Data inválida! Use dd/MM/yyyy.");
                        break;
                    }

                    if (tipo == 1) {

                        System.out.print("SIAPE: ");
                        String siape = scanner.nextLine();

                        System.out.print("Carga Horária: ");
                        double carga = scanner.nextDouble();
                        scanner.nextLine();

                        lista.add(new Professor(nome, cpf, data, siape, carga));

                        System.out.println("Professor cadastrado com sucesso!");

                    } else if (tipo == 2) {

                        System.out.print("Matrícula: ");
                        String matricula = scanner.nextLine();

                        System.out.print("CRE: ");
                        double cre = scanner.nextDouble();
                        scanner.nextLine();

                        lista.add(new Aluno(nome, cpf, data, matricula, cre));

                        System.out.println("Aluno cadastrado com sucesso!");

                    } else {
                        System.out.println("Tipo inválido!");
                    }

                    break;

                case 2:

                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia!");
                        break;
                    }

                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println(i + " - " + lista.get(i).getNome());
                    }

                    System.out.print("Escolha o índice para editar: ");
                    int idxEdit = scanner.nextInt();
                    scanner.nextLine();

                    if (idxEdit >= 0 && idxEdit < lista.size()) {

                        Usuario u = lista.get(idxEdit);

                        System.out.print("Novo nome: ");
                        u.setNome(scanner.nextLine());

                        System.out.print("Novo CPF: ");
                        String novoCpf = scanner.nextLine();

                        boolean cpfDuplicado = false;

                        for (int i = 0; i < lista.size(); i++) {

                            if (i != idxEdit &&
                                lista.get(i).getCpf().equals(novoCpf)) {

                                cpfDuplicado = true;
                                break;
                            }
                        }

                        if (cpfDuplicado) {
                            System.out.println("CPF já cadastrado!");
                            break;
                        }

                        u.setCpf(novoCpf);

                        System.out.print("Nova data (dd/MM/yyyy): ");

                        try {
                            u.setDataNascimento(sdf.parse(scanner.nextLine()));
                        } catch (ParseException e) {
                            System.out.println("Data inválida!");
                            break;
                        }

                        if (u instanceof Aluno) {

                            Aluno a = (Aluno) u;

                            System.out.print("Nova matrícula: ");
                            a.setMatricula(scanner.nextLine());

                            System.out.print("Novo CRE: ");
                            a.setCre(scanner.nextDouble());
                            scanner.nextLine();

                        } else if (u instanceof Professor) {

                            Professor p = (Professor) u;

                            System.out.print("Novo SIAPE: ");
                            p.setSiape(scanner.nextLine());

                            System.out.print("Nova carga horária: ");
                            p.setCargaHoraria(scanner.nextDouble());
                            scanner.nextLine();
                        }

                        System.out.println("Atualizado com sucesso!");

                    } else {
                        System.out.println("Índice inválido!");
                    }

                    break;

                case 3:

                    if (lista.isEmpty()) {

                        System.out.println("Nenhum usuário cadastrado.");

                    } else {

                        for (int i = 0; i < lista.size(); i++) {

                            System.out.println("\n====================");
                            System.out.println("Índice: " + i);
                            System.out.println(lista.get(i));
                        }
                    }

                    break;

                case 4:

                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia!");
                        break;
                    }

                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println(i + " - " + lista.get(i).getNome());
                    }

                    System.out.print("Escolha o índice para remover: ");
                    int idxRem = scanner.nextInt();
                    scanner.nextLine();

                    if (idxRem >= 0 && idxRem < lista.size()) {

                        lista.remove(idxRem);
                        System.out.println("Removido com sucesso!");

                    } else {
                        System.out.println("Índice inválido!");
                    }

                    break;

                case 5:

                    System.out.println("Encerrando...");
                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (op != 5);

        scanner.close();
    }
}
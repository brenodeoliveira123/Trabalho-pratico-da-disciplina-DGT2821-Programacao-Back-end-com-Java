import model.*;
import java.util.Scanner;

public class CadastroPOO {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
            PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
            int opcao;
            
            do {
                System.out.println("====================");
                System.out.println("""
                                   1 - Incluir Pessoa
                                   2 - Alterar Pessoa
                                   3 - Excluir Pessoa
                                   4 - Buscar pelo ID
                                   5 - Exibir todos
                                   6 - Persistir Dados
                                   7 - Recuperar Dados
                                   0 - Finalizar Programa""");
                System.out.println("====================");
                System.out.print("Escolha uma opcao: ");
                opcao = scanner.nextInt(); scanner.nextLine();
                
                switch (opcao) {
                    case 1 -> {
                        System.out.print("Tipo (1 - Fisica, 2 - Juridica): ");
                        int tipo = scanner.nextInt(); scanner.nextLine();
                        System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Nome: "); String nome = scanner.nextLine();
                        if (tipo == 1) {
                            System.out.print("CPF: "); String cpf = scanner.nextLine();
                            System.out.print("Idade: "); int idade = scanner.nextInt();
                            repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
                        } else {
                            System.out.print("CNPJ: "); String cnpj = scanner.nextLine();
                            repoJuridica.inserir(new PessoaJuridica(id, nome, cnpj));
                        }
                    }
                    case 2 -> {
                        System.out.print("Tipo (1 - Fisica, 2 - Juridica): ");
                        int tAlt = scanner.nextInt();
                        System.out.print("ID do registro a alterar: "); int idAlt = scanner.nextInt(); scanner.nextLine();
                        if (tAlt == 1) {
                            PessoaFisica pf = repoFisica.obter(idAlt);
                            if (pf != null) {
                                System.out.print("Novo Nome: "); pf.setNome(scanner.nextLine());
                                System.out.print("Novo CPF: "); pf.setCpf(scanner.nextLine());
                                System.out.print("Nova Idade: "); pf.setIdade(scanner.nextInt());
                                repoFisica.alterar(pf);
                            } else System.out.println("Nao encontrado.");
                        } else {
                            PessoaJuridica pj = repoJuridica.obter(idAlt);
                            if (pj != null) {
                                System.out.print("Novo Nome: "); pj.setNome(scanner.nextLine());
                                System.out.print("Novo CNPJ: "); pj.setCnpj(scanner.nextLine());
                                repoJuridica.alterar(pj);
                            } else System.out.println("Nao encontrado.");
                        }
                    }
                    case 3 -> {
                        System.out.print("Tipo (1 - Fisica, 2 - Juridica): ");
                        int tExc = scanner.nextInt();
                        System.out.print("ID para excluir: "); int idExc = scanner.nextInt();
                        if (tExc == 1) repoFisica.excluir(idExc);
                        else repoJuridica.excluir(idExc);
                    }
                    case 4 -> {
                        System.out.print("Tipo (1 - Fisica, 2 - Juridica): ");
                        int tExb = scanner.nextInt();
                        System.out.print("ID para exibir: "); int idExb = scanner.nextInt();
                        if (tExb == 1) { PessoaFisica pf = repoFisica.obter(idExb); if(pf != null) pf.exibir(); }
                        else { PessoaJuridica pj = repoJuridica.obter(idExb); if(pj != null) pj.exibir(); }
                    }
                    case 5 -> {
                        System.out.println("--- Pessoas Fisicas ---");
                        for (PessoaFisica pf : repoFisica.obterTodos()) pf.exibir();
                        System.out.println("--- Pessoas Juridicas ---");
                        for (PessoaJuridica pj : repoJuridica.obterTodos()) pj.exibir();
                    }
                    case 6 -> {
                        System.out.print("Prefixo do arquivo: "); String pref = scanner.nextLine();
                        try {
                            repoFisica.persistir(pref + ".fisica.bin");
                            repoJuridica.persistir(pref + ".juridica.bin");
                            System.out.println("Dados salvos com sucesso.");
                        } catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
                    }
                    case 7 -> {
                        System.out.print("Prefixo: "); String prefR = scanner.nextLine();
                        try {
                            repoFisica.recuperar(prefR + ".fisica.bin");
                            repoJuridica.recuperar(prefR + ".juridica.bin");
                            System.out.println("Dados recuperados com sucesso.");
                        } catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
                    }
                    case 0 -> System.out.println("Finalizando...");
                    default -> System.out.println("Opcao invalida.");
                }
            } while (opcao != 0);
        }
    }
}
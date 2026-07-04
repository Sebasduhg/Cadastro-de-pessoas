import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Pessoas> pessoa = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean executando = true;

        while (executando) {
            System.out.println("=====Cadastro de Pessoas=====");
            System.out.println("1- Cadastrar pessoa.\n" + "2- Procurar pessoa.\n" + "3- Remover pessoa.\n" + "4- Listar pessoas.\n" + "5- Sair.");
            System.out.print("Digite a opção desejada: ");
            try {
            int opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {

                case 1:
                    Pessoas p = new Pessoas();
                    System.out.print("Digite seu nome: ");
                    p.nome = sc.next();

                    System.out.print("Digite sua idade: ");
                    try {
                    p.idade = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println("Digite um número!");
                    }

                    if (p.idade >= 18) {
                        pessoa.add(p);
                        System.out.println("[SUCESSO] Cadastro realizado com sucesso!");
                    } else {
                        System.out.println("Idade menor que 18!\n" + "[ERRO] Cadastro não foi efetuado!");
                    }

                    break;

                case 2:
                    System.out.print("Digite o nome que deseja buscar: ");
                    String nomeBuscar = sc.next();
                    boolean encontrado = false;

                    for (Pessoas pes: pessoa) {
                        if (pes.nome.equalsIgnoreCase(nomeBuscar)) {
                            pes.apresentar();
                            encontrado = true;
                        }
                        if (!encontrado) {
                            System.out.println("Nome não encontrado!");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome que deseja remover: ");
                    String nomeRemover = sc.next();

                    for (int i = 0; i < pessoa.size(); i++) {
                        if (pessoa.get(i).nome.equalsIgnoreCase(nomeRemover)) {
                            pessoa.remove(i);
                            System.out.println("Indivíduo removido com sucesso!");
                        } else {
                            System.out.println("Indivíduo não encontrado!");
                        }
                    }
                    break;

                case 4:
                    for (Pessoas pes : pessoa) {
                        pes.apresentar();
                    }
                    break;

                case 5:
                    System.out.println("Programa encerrado com sucesso!");
                    executando = false;
                    break;

                default:
                    System.out.println("Selecione uma opção!");
                    break;
            }
            } catch (Exception e) {
                System.out.println("Digite um número!");
                sc.nextLine();
            }
        }
    sc.close();
    }
}
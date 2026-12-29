import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== CONTROLE FINANCEIRO ===");
            System.out.println("1 - Entrar");
            System.out.println("2 - Criar conta");
            System.out.println("0 - Sair");
            opcao = lerNumero("Opcao: ");

            if (opcao == 1) {
                String usuario = login();
                if (usuario != null) {
                    menuFinancas(usuario);
                }
            } else if (opcao == 2) {
                criarConta();
            } else if (opcao != 0) {
                System.out.println("Opcao invalida!");
            }
        }
        System.out.println("Ate logo!");
    }

    static void criarConta() {
        // o usuario vira parte do nome do arquivo, por isso so letras e numeros
        String usuario = lerTexto("Novo usuario: ").trim().toLowerCase();
        if (!usuario.matches("[a-z0-9]+")) {
            System.out.println("Use apenas letras e numeros.");
            return;
        }

        List<String> usuarios = Arquivo.ler("usuarios.txt");
        for (String linha : usuarios) {
            if (linha.split(";")[0].equals(usuario)) {
                System.out.println("Esse usuario ja existe.");
                return;
            }
        }

        String senha = lerTexto("Senha: ");
        if (senha.length() < 4 || senha.contains(";")) {
            System.out.println("A senha precisa ter 4 caracteres ou mais e nao pode ter ';'.");
            return;
        }

        usuarios.add(usuario + ";" + senha);
        Arquivo.salvar("usuarios.txt", usuarios);
        System.out.println("Conta criada!");
    }

    // retorna o nome do usuario ou null se errar a senha
    static String login() {
        String usuario = lerTexto("Usuario: ").trim().toLowerCase();
        String senha = lerTexto("Senha: ");

        for (String linha : Arquivo.ler("usuarios.txt")) {
            if (linha.equals(usuario + ";" + senha)) {
                return usuario;
            }
        }
        System.out.println("Usuario ou senha incorretos.");
        return null;
    }

    static void menuFinancas(String usuario) {
        ArrayList<Lancamento> lancamentos = carregar(usuario);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- Ola, " + usuario + " ---");
            System.out.println("1 - Adicionar receita");
            System.out.println("2 - Adicionar despesa");
            System.out.println("3 - Ver extrato e saldo");
            System.out.println("4 - Excluir lancamento");
            System.out.println("0 - Deslogar");
            opcao = lerNumero("Opcao: ");

            switch (opcao) {
                case 1:
                    adicionar(lancamentos, "RECEITA", usuario);
                    break;
                case 2:
                    adicionar(lancamentos, "DESPESA", usuario);
                    break;
                case 3:
                    extrato(lancamentos);
                    break;
                case 4:
                    excluir(lancamentos, usuario);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        }
    }

    static void adicionar(ArrayList<Lancamento> lancamentos, String tipo, String usuario) {
        String descricao = lerTexto("Descricao: ").replace(";", ",");
        double valor = lerValor("Valor: ");

        lancamentos.add(new Lancamento(tipo, descricao, valor));
        salvar(lancamentos, usuario);
        System.out.println("Salvo!");
    }

    static void extrato(ArrayList<Lancamento> lancamentos) {
        if (lancamentos.isEmpty()) {
            System.out.println("Nenhum lancamento ainda.");
            return;
        }

        double saldo = 0;
        for (int i = 0; i < lancamentos.size(); i++) {
            Lancamento l = lancamentos.get(i);
            System.out.printf("%d. %s - %s - R$ %.2f%n", i + 1, l.tipo, l.descricao, l.valor);

            if (l.tipo.equals("RECEITA")) {
                saldo += l.valor;
            } else {
                saldo -= l.valor;
            }
        }
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }

    static void excluir(ArrayList<Lancamento> lancamentos, String usuario) {
        extrato(lancamentos);
        if (lancamentos.isEmpty()) {
            return;
        }

        int numero = lerNumero("Numero para excluir: ");
        if (numero < 1 || numero > lancamentos.size()) {
            System.out.println("Numero invalido.");
            return;
        }
        lancamentos.remove(numero - 1);
        salvar(lancamentos, usuario);
        System.out.println("Excluido!");
    }

    static ArrayList<Lancamento> carregar(String usuario) {
        ArrayList<Lancamento> lista = new ArrayList<>();
        for (String linha : Arquivo.ler("lancamentos_" + usuario + ".txt")) {
            String[] partes = linha.split(";");
            lista.add(new Lancamento(partes[0], partes[1], Double.parseDouble(partes[2])));
        }
        return lista;
    }

    static void salvar(ArrayList<Lancamento> lancamentos, String usuario) {
        ArrayList<String> linhas = new ArrayList<>();
        for (Lancamento l : lancamentos) {
            linhas.add(l.paraLinha());
        }
        Arquivo.salvar("lancamentos_" + usuario + ".txt", linhas);
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }

    static int lerNumero(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem).trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    static double lerValor(String mensagem) {
        while (true) {
            try {
                // aceita virgula, ex: 10,50
                double valor = Double.parseDouble(lerTexto(mensagem).trim().replace(",", "."));
                if (valor > 0) {
                    return valor;
                }
                System.out.println("O valor precisa ser maior que zero.");
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido.");
            }
        }
    }
}

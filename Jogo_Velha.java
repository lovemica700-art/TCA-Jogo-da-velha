import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Jogo_Velha {

    final static Scanner MIZA = new Scanner(System.in);
    static final String NOME_ARQUIVO = "historico_jogos.txt";

    // Imprime o cabeçalho do jogo
    public static void printVet(String[] txt) {
        for (int i = 0; i < txt.length; i++) {
            System.out.println(txt[i]);
        }
    }

    // Desenha o tabuleiro no terminal
    static void mostrar(char[][] tab) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println("   " + tab[i][0] + " | " + tab[i][1] + " | " + tab[i][2]);
            if (i < 2)
                System.out.println("  ---+---+---");
        }
        System.out.println();
    }

    // Verifica se houve vitória
    static boolean verificarVitoria(char[][] tab, char p) {
        for (int i = 0; i < 3; i++) {
            if ((tab[i][0] == p && tab[i][1] == p && tab[i][2] == p) ||
                (tab[0][i] == p && tab[1][i] == p && tab[2][i] == p)) {
                return true;
            }
        }
        if ((tab[0][0] == p && tab[1][1] == p && tab[2][2] == p) ||
            (tab[0][2] == p && tab[1][1] == p && tab[2][0] == p)) {
            return true;
        }
        return false;
    }

    // Salva o resultado em um arquivo de texto simples
    static void salvarNoArquivo(String textoResultado) {
        try {
            FileWriter fw = new FileWriter(NOME_ARQUIVO, true); // true para adicionar ao final
            fw.write(textoResultado + "\n");
            fw.close();
            System.out.println("-> Jogo salvo com sucesso no arquivo de texto!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    // Lê e lista o conteúdo do arquivo de texto
    static void listarArquivo() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            System.out.println("\nNenhum jogo salvo ainda.");
            return;
        }
       
        try {
            Scanner leitorArquivo = new Scanner(arquivo);
            System.out.println("\n--- HISTÓRICO DE JOGOS SALVOS ---");
            while (leitorArquivo.hasNextLine()) {
                System.out.println(leitorArquivo.nextLine());
            }
            leitorArquivo.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo.");
        }
    }

    public static void main(String[] args) {
        String[] texto = {
            "................................................",
            "                                                ",
            "********** BEM VINDO AO JOGO DA VELHA **********",
            "                                                ",
            "................................................"
        };
        printVet(texto);

        int opcao;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Jogar (Cadastrar Jogadores e Iniciar)");
            System.out.println("2. Listar histórico de jogos salvos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = MIZA.nextInt();
            MIZA.nextLine(); // limpar o buffer

            if (opcao == 1) {
                System.out.print("\nDigite o nome do Jogador 1 (X): ");
                String nomeJogador1 = MIZA.nextLine();
                System.out.print("Digite o nome do Jogador 2 (O): ");
                String nomeJogador2 = MIZA.nextLine();

                // Cria o tabuleiro 3x3 limpo
                char[][] tab = new char[3][3];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        tab[i][j] = ' ';
                    }
                }

                char simboloAtual = 'X';
                String nomeAtual = nomeJogador1;
                int jogadas = 0;
                boolean jogoTerminado = false;
                String vencedor = "Empate";

                // Loop da partida
                while (!jogoTerminado && jogadas < 9) {
                    mostrar(tab);
                    System.out.println("Partida: " + nomeJogador1 + " (X) vs " + nomeJogador2 + " (O)");
                    System.out.println("Vez de: " + nomeAtual + " (" + simboloAtual + ")");
                    System.out.print("Digite a linha (0 a 2): ");
                    int linha = MIZA.nextInt();
                    System.out.print("Digite a coluna (0 a 2): ");
                    int coluna = MIZA.nextInt();

                    if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3 && tab[linha][coluna] == ' ') {
                        tab[linha][coluna] = simboloAtual;
                        jogadas++;

                        if (verificarVitoria(tab, simboloAtual)) {
                            mostrar(tab);
                            System.out.println("Fim de jogo! " + nomeAtual + " (" + simboloAtual + ") venceu!");
                            vencedor = "Vencedor: " + nomeAtual + " (" + simboloAtual + ")";
                            jogoTerminado = true;
                        } else if (jogadas == 9) {
                            mostrar(tab);
                            System.out.println("Deu velha! O jogo empatou.");
                            vencedor = "Empate";
                            jogoTerminado = true;
                        }

                        // Troca o símbolo e o nome do jogador da vez
                        if (simboloAtual == 'X') {
                            simboloAtual = 'O';
                            nomeAtual = nomeJogador2;
                        } else {
                            simboloAtual = 'X';
                            nomeAtual = nomeJogador1;
                        }
                    } else {
                        System.out.println("Jogada inválida! Tente novamente.");
                    }
                }

                // Salva automaticamente ao terminar a partida em um arquivo de texto
                String dadosPartida = "Jogadores: " + nomeJogador1 + " (X) vs " + nomeJogador2 + " (O) | Resultado: " + vencedor;
                salvarNoArquivo(dadosPartida);

            } else if (opcao == 2) {
                listarArquivo();
            }

        } while (opcao != 0);

        System.out.println("Programa encerrado.");
    }
}
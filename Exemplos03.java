import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ===================================================
        // 1. TIPOS PRIMITIVOS
        // ===================================================
        int idade = 25;          // inteiro
        double altura = 1.75;    // ponto flutuante
        char inicial = 'F';      // caractere
        boolean ativo = true;    // lógico
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Inicial: " + inicial);
        System.out.println("Ativo: " + ativo);

        // ===================================================
        // 2. OPERADORES ARITMÉTICOS
        // ===================================================
        int a = 10, b = 3;
        System.out.println("Soma: " + (a + b));
        System.out.println("Subtração: " + (a - b));
        System.out.println("Multiplicação: " + (a * b));
        System.out.println("Divisão: " + (a / b));   // divisão inteira
        System.out.println("Resto: " + (a % b));     // módulo

        // ===================================================
        // 3. OPERADORES LÓGICOS
        // ===================================================
        boolean x = true, y = false;
        System.out.println("x && y: " + (x && y)); // E lógico
        System.out.println("x || y: " + (x || y)); // OU lógico
        System.out.println("!x: " + (!x));         // NÃO lógico

        // ===================================================
        // 4. PRECEDÊNCIA DE OPERADORES
        // ===================================================
        int resultado = 10 + 5 * 2;   // multiplicação tem prioridade
        int resultado2 = (10 + 5) * 2; // parênteses mudam a ordem
        System.out.println("Resultado sem parênteses: " + resultado);
        System.out.println("Resultado com parênteses: " + resultado2);

        // ===================================================
        // 5. ENTRADA E SAÍDA DE DADOS
        // ===================================================
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine(); // entrada de texto
        System.out.println("Olá, " + nome + "! Seja bem-vindo.");

        // ===================================================
        // 6. LAÇOS DE REPETIÇÃO
        // ===================================================
        System.out.println("Usando for:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Contagem: " + i);
        }

        System.out.println("Usando while:");
        int contador = 1;
        while (contador <= 5) {
            System.out.println("Número: " + contador);
            contador++;
        }

        // ===================================================
        // 7. ESTRUTURAS DE CONTROLE
        // ===================================================
        int nota = 75;
        if (nota >= 70) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }

        int opcao = 2;
        switch (opcao) {
            case 1:
                System.out.println("Opção 1 escolhida.");
                break;
            case 2:
                System.out.println("Opção 2 escolhida.");
                break;
            default:
                System.out.println("Opção inválida.");
        }

        sc.close();
    }
}

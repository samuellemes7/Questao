import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quiz {

    static class Pergunta {
        String texto;
        String[] opcoes;
        char respostaCorreta; // 'A', 'B', 'C', 'D', 'E'

        public Pergunta(String texto, String[] opcoes, char respostaCorreta) {
            this.texto = texto;
            this.opcoes = opcoes;
            this.respostaCorreta = respostaCorreta;
        }

        public boolean verificarResposta(char respostaUsuario) {

            return Character.toUpperCase(respostaUsuario) == respostaCorreta;
        }

        public void exibirPergunta(int numero) {
            System.out.println("\n--- QUESTÃO " + numero + " ---");
            System.out.println(texto);
            for (int i = 0; i < opcoes.length; i++) {
                System.out.println((char) ('A' + i) + ") " + opcoes[i]);
            }
            System.out.print("Sua resposta (A, B, C, D ou E): ");
        }
    }
    // ---------------------------------------------------

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Pergunta> quiz = new ArrayList<>();
        int pontuacao = 0;

        quiz.add(new Pergunta(
                "Qual é a palavra-chave usada para declarar uma classe em Java?",
                new String[]{"interface", "method", "class", "public", "void"},
                'C'
        ));

        quiz.add(new Pergunta(
                "Qual é o tipo de dado primitivo usado para armazenar um número inteiro, geralmente de 32 bits?",
                new String[]{"float", "String", "double", "int", "boolean"},
                'D'
        ));

        quiz.add(new Pergunta(
                "Qual é a assinatura correta do método principal (main) para iniciar um programa Java?",
                new String[]{"public void main(String[] args)", "public static main(String args[])", "private static void main(String[] args)", "public static void main(String args)", "public static void main(String[] args)"},
                'E'
        ));

        quiz.add(new Pergunta(
                "Qual palavra-chave é usada para indicar que uma variável não pode ter seu valor alterado (constante)?",
                new String[]{"static", "volatile", "final", "abstract", "const"},
                'C'
        ));

        quiz.add(new Pergunta(
                "O que significa 'JVM' em Java?",
                new String[]{"Java Version Manager", "Joint Venture Model", "Java Virtual Machine", "Java Validation Module", "Junction Vector Method"},
                'C'
        ));

        quiz.add(new Pergunta(
                "Qual estrutura de controle de fluxo executa o corpo do loop pelo menos uma vez?",
                new String[]{"while", "for", "if-else", "switch", "do-while"},
                'E'
        ));

        quiz.add(new Pergunta(
                "Qual operador é usado para criar uma instância (objeto) de uma classe?",
                new String[]{"create", "instanceof", "class", "new", "this"},
                'D'
        ));

        quiz.add(new Pergunta(
                "Qual é o valor padrão de uma variável de referência (objeto) que não foi inicializada?",
                new String[]{"0", "true", "empty", "null", "undefined"},
                'D'
        ));

        quiz.add(new Pergunta(
                "Em Java, qual é a classe mãe de todas as outras classes (a classe base da hierarquia)?",
                new String[]{"Main", "System", "Class", "Object", "Root"},
                'D'
        ));

        quiz.add(new Pergunta(
                "Qual é o símbolo usado para terminar uma instrução (statement) em Java?",
                new String[]{"Ponto final (.)", "Vírgula (,)", "Ponto e vírgula (;)", "Dois pontos (:)", "Cifrão ($)"},
                'C'
        ));

        // --- 5 NOVAS QUESTÕES DE JAVA BÁSICO ---

        quiz.add(new Pergunta(
                "Qual instrução é usada em Java para imprimir uma linha de texto no console, seguida por uma quebra de linha?",
                new String[]{"System.out.print(\"Texto\");", "print.line(\"Texto\");", "System.out.println(\"Texto\");", "Console.writeLine(\"Texto\");", "System.out.output(\"Texto\");"},
                'C'
        ));

        quiz.add(new Pergunta(
                "Qual é a palavra-chave correta para iniciar um bloco de código que só deve ser executado se uma condição for verdadeira?",
                new String[]{"loop", "while", "if", "else", "then"},
                'C'
        ));

        quiz.add(new Pergunta(
                "Qual operador lógico é usado para representar a operação E (AND) em Java?",
                new String[]{"|", "&&", "!", "||", "<>"},
                'B'
        ));

        quiz.add(new Pergunta(
                "Qual é o nome correto do tipo de dado primitivo que armazena valores de verdadeiro ou falso?",
                new String[]{"TrueFalse", "bool", "boolean", "logic", "BooleanValue"},
                'C'
        ));

        quiz.add(new Pergunta(
                "Qual é a sintaxe correta para declarar uma variável inteira chamada 'contador' e inicializá-la com o valor 1?",
                new String[]{"contador int = 1;", "int contador = 1;", "int 1 = contador;", "integer contador = 1;", "declare int contador = 1;"},
                'B'
        ));


        System.out.println("--- BEM-VINDO AO QUIZ BÁSICO DE JAVA ---");
        System.out.println("Responda às 15 perguntas digitando a letra da alternativa correta (A, B, C, D ou E).");

        for (int i = 0; i < quiz.size(); i++) {
            Pergunta p = quiz.get(i);
            p.exibirPergunta(i + 1);

            String entrada = scanner.nextLine();
            char respostaUsuario = ' ';

            if (!entrada.isEmpty()) {
                respostaUsuario = entrada.toUpperCase().charAt(0);
            }

            if (p.verificarResposta(respostaUsuario)) {
                System.out.println("✅ Correto!");
                pontuacao++;
            } else {
                System.out.println("❌ Incorreto. A resposta correta era: " + p.respostaCorreta);
            }
        }

        System.out.println("\n--- QUIZ CONCLUÍDO ---");
        System.out.println("Sua pontuação final é: " + pontuacao + " de " + quiz.size());


        scanner.close();
    }
}
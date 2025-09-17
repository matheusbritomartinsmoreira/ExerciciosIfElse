/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
 package programafrutas2;
        import java.util.Scanner; // Importa a classe Scanner. Ela serve para ler os dados do teclado.
/**
 *
 * @autor Matheus Brito Martins Moreira
 */
public class ProgramaFrutas2 { // É a classe principal do programa
    public static void main(String[] args) { // É o método principal onde o programa começa
        Scanner sc = new Scanner(System.in); // Cria o objeto Scanner para capturar o que o usuário digitar

        try { // Esta parte executa o código, e se der erro o catch trata.
            System.out.print("Digite um número de 1 a 3: "); // Escreve uma mensagem na tela para o usuário.
            int numero = sc.nextInt(); // Lê um número inteiro.

            switch (numero) { // Switch mais compacto, 
                case 1 -> System.out.println("Maçã"); // Se digitado 1, aparece "maçã" na tela
                case 2 -> System.out.println("Banana"); // Se digitado 2, aparece "banana"
                case 3 -> System.out.println("Laranja"); // Se digitado 3, "laranja"
                default -> System.out.println("Fruta inválida"); // Se outro número INTEIRO for escrito
            }

        } catch (Exception e) { // Trata se você colocou uma informação não pedida no "try"
            System.out.println("Erro: digite apenas números inteiros!"); // Se QUALQUER outro valor for inserido
        } finally { // Aqui sempre será executado ao final do código
            System.out.println("Programa encerrado."); // Mostra a mensagem final
            sc.close(); // Fecha o Scanner. Sem ele é impossível o input de informação pelo usuário
        }
    }
}
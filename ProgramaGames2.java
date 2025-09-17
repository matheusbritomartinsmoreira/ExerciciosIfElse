/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programagames2;

/**
 *
 * @autor Matheus Brito Martins Moreira
 */
import java.util.Scanner; // Importa Scanner para ser criado

public class ProgramaGames2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Cria novo Scanner para receber Input do usuário

        try { // Vai executar se o input estiver dentro das normas
            System.out.print("Digite um número de 1 a 5: "); // Mostra uma mensagem única na tela
            int numero = sc.nextInt(); // Nova vriável int "numero", para receber Input

            switch (numero) { // Escolhe um dos cases
                case 1 -> System.out.println("Minecraft, o melhor!"); // A partir daqui, mostra um nome de jogo na tela
                case 2 -> System.out.println("FIFA");
                case 3 -> System.out.println("Fortnite");
                case 4 -> System.out.println("Call of Duty");
                case 5 -> System.out.println("The Sims");
                default -> System.out.println("Jogo não encontrado"); // Mostra esta mensagem se for outro int
            }

        } catch (Exception e) {
            System.out.println("Erro: digite apenas números inteiros!"); // Se for fora de int
        } finally { // Executa todo final de código
            System.out.println("Programa encerrado."); // Encerra o código
            sc.close(); // Fecha o Scanner
        }
    }
}
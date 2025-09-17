/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programasemana2;

/**
 *
 * @autor Matheus Brito Martins Moreira
 */
import java.util.Scanner; // Importa o Scanner para poder ser usado

public class ProgramaSemana2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Cria o novo Scanner

        try { // Executa se o input estiver dentro das normas
            System.out.print("Digite um número de 1 a 7: "); // Programa pede Input ao usuário
            int numero = sc.nextInt(); // Variável int "numero" criada. Aqui ela também vai receber um Input
 // Mostrará um dia da semana para cada número (1 a 7)
            switch (numero) { // Programa decide um case
                case 1 -> System.out.println("Domingo"); // Um dia da semana a cada case
                case 2 -> System.out.println("Segunda-feira");
                case 3 -> System.out.println("Terça-feira");
                case 4 -> System.out.println("Quarta-feira");
                case 5 -> System.out.println("Quinta-feira");
                case 6 -> System.out.println("Sexta-feira");
                case 7 -> System.out.println("Sábado");
                default -> System.out.println("Dia inválido"); // Se for um int fora de 1 a 7
            }

        } catch (Exception e) { // Se não for Input de int
            System.out.println("Erro: digite apenas números inteiros!");
        } finally { // Executa todo final de código
            System.out.println("Programa encerrado."); // Mensagem de encerramento
            sc.close(); // Fecha o Scanner, não gasta mais memória guardando Input.
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listafocomulheres;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
/**
 *
 * @author levis
 */
public class Main {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            List<Pessoa> pessoas = new ArrayList<>();
            
            System.out.println("Digite no formato: Nome, Sexo");
            System.out.println("Digite 0 para encerrar");
            
            while (true) {
                String entrada = scanner.nextLine();
                
                if (entrada.equals("0")) {
                    break;
                }
                
                String[] dados = entrada.split(",");
                
                if (dados.length != 2) {
                    System.out.println("Formato inválido. Use: Nome, Sexo");
                    continue;
                }
                
                String nome = dados[0].trim();
                String sexo = dados[1].trim();
                
                pessoas.add(new Pessoa(nome, sexo));
            }
            
            // Lista com TODOS os nomes
            List<String> todosNomes = pessoas.stream()
                    .map(Pessoa::getNome)
                    .collect(Collectors.toList());
            
            // Lista somente com mulheres
            List<String> mulheres = pessoas.stream()
                    .filter(p -> p.getSexo().equalsIgnoreCase("F"))
                    .map(Pessoa::getNome)
                    .collect(Collectors.toList());
            
            System.out.println("\nTodos os cadastrados:");
            todosNomes.forEach(System.out::println);
            
            System.out.println("\nMulheres cadastradas:");
            mulheres.forEach(System.out::println);
        }
    }
}
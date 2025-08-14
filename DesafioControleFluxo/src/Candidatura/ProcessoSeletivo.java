package Candidatura;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ProcessoSeletivo {
    public static void main(String[] args) {
        // Case 1 Análise de candidatos

        // analisarCandidatos(1900.0);
        // analisarCandidatos(2100.0);
        // analisarCandidatos(2000.0);

        // Case 2 Seleção de candidatos
        // selecaoCandidatos();

        // Case 3 Imprimindo uma lista com os candidatos selecionados
        // ImprimirSelecionados();

        // Case 4 Fazendo ligações para cada candidato selecionado no maximo 3 vezes
        String [] candidatos = {"Davi", "Maria", "Joana", "Gabriel", "Ana"};
        for(String candidato : candidatos) {
            entrandoEmContato(candidato);
        }
    }

    // Case 1 Análise de candidatos
    static void analisarCandidatos(double salarioPretendido) {
        // salarioBase fixado em 2000
        double salarioBase = 2000.0;

        // se o salario pretendido for maior que o salario base
        if (salarioPretendido > salarioBase) {
            System.out.println("Ligar para o candidato");
        } else if (salarioPretendido == salarioBase) {
            System.out.println("Aguardando demais candidatos");
        } else {
            System.out.println("Não ligar para o candidato");
        }
    }

    // Case 2 Seleção de candidatos
    static void selecaoCandidatos() {
        String [] candidatos = {"Fulano", "Ciclano", "Beltrano", "Sicrano", "Joaquim", "Davi", "Maria", "Joana", "Gabriel", "Ana"};
        int candidatosSelecionados = 0;
        int candidatoAtual = 0;
        double salarioBase = 2000.0;
        while (candidatosSelecionados < 5 && candidatoAtual < candidatos.length) {
            String candidato = candidatos[candidatoAtual];
            double salarioPretendido = valorPretendido();
            System.out.println("O candidato " + candidato + " Solicitou " + salarioPretendido);
            if (salarioPretendido >= salarioBase) {
                System.out.println("O candidato " + candidato + " foi selecionado para a vaga");
                candidatosSelecionados++;
            } else {
                System.out.println("O candidato " + candidato + " foi reprovado");
            }
            candidatoAtual++;
        }
    }

    static double valorPretendido() {
        return ThreadLocalRandom.current().nextDouble(1800.0, 2200.0);
    }

    // Case 3 Imprimindo uma lista com os candidatos selecionados
    static void ImprimirSelecionados() {
        String [] candidatos = {"Davi", "Maria", "Joana", "Gabriel", "Ana"};
        System.out.println("Imprimindo a lista de candidatos informando o indice do elemento");
        for (int indice =0; indice < candidatos.length; indice++) {
            System.out.println("O candidato de numero " + ( indice + 1) + " se chama " + candidatos[indice]);
        }

        System.out.println("Forma abreviada de interação for each");
        for (String candidato : candidatos) {
            System.out.println("O candidato selecionado foi " + candidato);
        }
    }

    // Case 4 Fazendo ligações para cada candidato selecionado no maximo 3 vezes
    static boolean atender() {
        return new Random().nextInt(3)==1;
    }

    static void entrandoEmContato (String candidato) {
        int tentativasRealizadas = 1;
        boolean continuaEntrandoEmContato = true;
        boolean atendeu = false;
        do { 
            atendeu = atender();
            continuaEntrandoEmContato = !atendeu;
            if (continuaEntrandoEmContato) {
                System.out.println("Tentativa " + tentativasRealizadas);
                tentativasRealizadas++;
            } else {
                System.out.println("Contato efetuado com sucesso com " + candidato);
            }
        } while (continuaEntrandoEmContato && tentativasRealizadas < 3);

        if(atendeu) {
            System.out.println("Conseguimos conversar com " + candidato + " na tentativa " + tentativasRealizadas);
        } else {
            System.out.println("Nao conseguimos conversar com " + candidato + " na tentativa " + tentativasRealizadas);
        }
    }
}

package Entities;

import java.util.Scanner;
import java.util.Locale;

public class MenuEscola {
   public void iniciar() {
       Scanner scanner = new Scanner(System.in);
       scanner.useLocale(Locale.forLanguageTag("pt-BR"));

       System.out.println("Digite o nome do aluno");
       String nome = scanner.nextLine();

       boolean matriculado;
       while (true) {
           System.out.println("O aluno está matriculado? Digite sim ou não:");
           String resposta = scanner.nextLine().trim();

           if (resposta.equalsIgnoreCase("sim")) {
               matriculado = true;
               break;
           } else if (resposta.equalsIgnoreCase("não") || resposta.equalsIgnoreCase("nao")) {
               matriculado = false;
               break;
           }

           System.out.println("Resposta inválida. Digite sim ou não.");
       }

       if (!matriculado) {
           System.out.println("Operação encerrada: aluno não matriculado.");
           return;
       }
           System.out.println("Digite a nota da prova Jojos");
           double notaJojos = scanner.nextDouble();

       while (notaJojos < 0 || notaJojos > 10) {
           System.out.println("A nota máxima é 10. Digite novamente:");
           notaJojos = scanner.nextDouble();
       }

           System.out.println("Digite a nota da prova Naruto");
           double notaNaruto = scanner.nextDouble();

       while (notaNaruto > 10) {
           System.out.println("A nota máxima é 10. Digite novamente:");
           notaNaruto = scanner.nextDouble();
       }

           System.out.println("Digite a nota do trabalho");
           double notaTrabalho = scanner.nextDouble();

       while (notaTrabalho > 10) {
           System.out.println("A nota máxima é 10. Digite novamente:");
           notaTrabalho = scanner.nextDouble();
       }

           Aluno alunoJean = new Aluno(matriculado, nome, notaJojos, notaNaruto, notaTrabalho);

           Professor professorCarlos = new Professor(true, "Carlos");
           professorCarlos.CalcularMedia(alunoJean);
           professorCarlos.AplicarProvaFinal(alunoJean);

           System.out.println("media" + " " + alunoJean.getMedia());

       }
   }

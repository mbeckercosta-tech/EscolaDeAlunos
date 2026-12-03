package Entities;

public class Professor {
    boolean empregado;
    String nome;

    public void CalcularMedia (Aluno aluno) {
        double media = ((aluno.getNotaProvaJojos()) + aluno.getNotaProvaNaruto() + aluno.getNotaTrabalhoHXH()) / 3 ;
          aluno.setMedia(media);



    }
    public void AplicarProvaFinal(Aluno aluno) {
        double media = aluno.getMedia();
        if (media >= 6) {
            System.out.println("aluno aprovado, sem prova final");


        }

        else System.out.println("prova final necessaria!");
        mediaFaltante(aluno);
    }

    public void mediaFaltante(Aluno aluno){
        if (aluno.getMedia() < 6) {
                double faltam = 6 - aluno.getMedia();
                System.out.println("Faltam " + faltam + " pontos para ser aprovado!.");

        }
    }


    public Professor(boolean empregado, String nome){
        this.empregado = empregado;
        this.nome = nome;


    }

    }



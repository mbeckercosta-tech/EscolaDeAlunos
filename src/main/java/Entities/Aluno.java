package Entities;

public class Aluno {

    boolean matriculado;
    String nome;
    private double notaProvaNaruto;
    private double notaProvaJojos;
    private double notaTrabalhoHXH;
    private double media;


    public double getNotaProvaNaruto() {
        return notaProvaNaruto;
    }


    public void setNotaProvaNaruto(double notaProvaNaruto) {
        this.notaProvaNaruto = notaProvaNaruto;
    }

    public double getNotaProvaJojos() {
        return notaProvaJojos;
    }

    public void setNotaProvaJojos(double notaProvaJojos) {
        this.notaProvaJojos = notaProvaJojos;
    }

    public double getNotaTrabalhoHXH() {
        return notaTrabalhoHXH;
    }

    public void setNotaTrabalhoHXH(double notaTrabalhoHXH) {
        this.notaTrabalhoHXH = notaTrabalhoHXH;

    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }


    public Aluno(boolean matriculado, String nome, double notaProvaJojos, double notaProvaNaruto, double notaTrabalhoHXH) {
        this.matriculado = matriculado;
        this.nome = nome;
        this.notaProvaJojos = notaProvaJojos;
        this.notaProvaNaruto = notaProvaNaruto;
        this.notaTrabalhoHXH = notaTrabalhoHXH;


    }
}



package model;

public class Filme{

    private String titulo;
    private String genero; //comédia,ação,etc...
    private int duracao; //duração em minutos

    //construtores
    public Filme(String titulo, String genero, int duracao){
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
    }

    public Filme(){
        this.titulo = "Teste";
        this.genero = "Comédia";
        this.duracao = 120;
    }


    //método específico
    public void identificacao(){
        System.out.println("O Filme " + titulo + " é de " + genero + " e tem duração de " + duracao + " minutos");
    }


    //getters e setters

    //get
    public String getTitulo(){
        return titulo;
    }

    public String getGenero(){
        return genero;
    }

    public int getDuracao(){
        return duracao;
    }

    //set
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public void setDuracao(int duracao){
        this.duracao = duracao;
    }


    //mostra o objeto em forma de texto
    @Override
    public String toString(){
        return "Filme [Título = " + titulo + ", gênero = " + genero + ", duração = " + duracao + "]";
    }

}
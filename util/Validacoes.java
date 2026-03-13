/*
 * Classe para validação de título, gênero e duração
 * Retorna as suas respectivas mensagens de erro
*/

package util;

public class Validacoes {
    private Validacoes(){

    }

    //Validação do título
    //Valido
    public static boolean tituloValido(String titulo){
        return !(titulo == null || titulo.trim().isEmpty() ); //verifica tudo que for digitado
    }

    //Erro
    public static String mensagemErroTitulo(String titulo){
        if (titulo == null || titulo.trim().isEmpty()){
            return "Erro: o título não pode ser vazio";
        }
        return "";
    }

    //Validação do gênero
    //Valido
    public static boolean generoValido(String genero){
        return !(genero == null || genero.trim().isEmpty() || genero.matches(".*\\d+.*") ); //verifica tudo que for digitado
    }

    //Erro
    public static String mensagemErroGenero(String genero){
        if (genero == null || genero.trim().isEmpty()){
            return "Erro: o gênero não pode ser vazio";
        } else if (genero.matches(".*\\d+.*")){
            return "Erro: o gênero não pode conter números";
        }
        return "";
    }

    //Validação da duração (minutos)
    //Valido
    public static boolean duracaoValida (int duracao){
        return duracao > 0;
    }

    //Erro
    public static String mensagemErroDuracao(int duracao){
        if(duracao <= 0){
            return "Erro: a duração não pode ser negativa e nem nula";
        }
        return "";
    }

}
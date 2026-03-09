package util;

public class Validacoes {
    private Validacoes(){

    }
    public static boolean nomeValido(String nome){
        return !(nome == null || nome.trim().isEmpty() || nome.matches(".*\\d+.*") ); //verifica tudo que for digitado
    }

    public static String mensagemErroNome(String nome){
        if (nome == null || nome.trim().isEmpty()){
            return "Erro: o nome não pode ser vazio";
        } else if (nome.matches(".*\\d+.*")){
            return "Erro: o nome não pode conter números";
        }
        return "";
    }

    public static boolean idadeValida (int idade){
        return idade >= 0 && idade <= 150;
    }

    public static String mensagemErroIdade(int idade){
        if(idade < 0){
            return "Erro: a idade não pode ser negativa";
        } else if (idade > 150){
            return "Erro: idade inválida";
        }
        return "";
    }

    public static boolean alturaValida(double altura){
        return altura >=0 && altura <3;
    }

    public static String mensagemErroAltura(double altura){
        if(altura < 0){
            return "Erro: a altura não pode ser negativa";
        } else if (altura >= 3){
            return "Erro: altura inválida";
        }
        return "";
    }

}

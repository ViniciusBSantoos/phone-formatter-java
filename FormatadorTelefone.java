// Classe responsável por validar e formatar números de telefone
public class FormatadorTelefone {

    // Método que recebe qualquer entrada e retorna o telefone formatado
    public String formatar(String entrada) {

        // Remove tudo que não for número
        String numeros = entrada.replaceAll("\\D", "");

        // Verifica a quantidade de números digitados

        // Telefone fixo sem DDD
        if (numeros.length() == 8) {

            return "Tipo: Telefone Fixo\nNúmero: "
                    + numeros.substring(0, 4)
                    + "-"
                    + numeros.substring(4);

        }

        // Celular sem DDD
        else if (numeros.length() == 9) {

            return "Tipo: Celular\nNúmero: "
                    + numeros.substring(0, 5)
                    + "-"
                    + numeros.substring(5);

        }

        // Telefone fixo com DDD
        else if (numeros.length() == 10) {

            return "Tipo: Telefone Fixo\nNúmero: ("
                    + numeros.substring(0, 2)
                    + ")"
                    + numeros.substring(2, 6)
                    + "-"
                    + numeros.substring(6);

        }

        // Celular com DDD
        else if (numeros.length() == 11) {

            return "Tipo: Celular\nNúmero: ("
                    + numeros.substring(0, 2)
                    + ")"
                    + numeros.substring(2, 7)
                    + "-"
                    + numeros.substring(7);

        }

        // Qualquer outra quantidade é inválida
        else {

            return "Entrada inválida.";

        }

    }

}
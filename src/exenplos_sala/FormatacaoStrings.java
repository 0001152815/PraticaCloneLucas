package exenplos_sala;

public class FormatacaoStrings {
    public static void main(String[]args){
        System.out.println("\n===SRING===");
        String frase = "Java e Incrivel!";

        System.out.println("frase original: "+ frase);
        System.out.println("tamanho: "+ frase.length());
        System.out.println("maiusculas: "+ frase.toUpperCase());
        System.out.println("minusculas "+ frase.toLowerCase());
        System.out.println("comten 'Java'? "+ frase.contains("Java"));
        System.out.println("substring (0,6): "+ frase.substring(0,6));
        System.out.println("\n=== FIM DO PROGRAMA===");

    }

}

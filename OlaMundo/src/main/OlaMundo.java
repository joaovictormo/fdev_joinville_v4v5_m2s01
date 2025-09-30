package main;

import java.util.Scanner;

public class OlaMundo {
  /*public static void main(String[] args) {
    final String OLA_MUNDO = "Olá, Mundo!";

    System.out.println(OLA_MUNDO);

    System.out.println("Bem vindo(a) ao Java!");

    long idade1 = 2147483648L;

    byte umByte = 127;

    int idade2 = 35;

    String nomeDoUsuario;

    nomeDoUsuario = "João";

    double altura = 1.76;

    System.out.printf("A altura de %s é de: %.2fm.%n", nomeDoUsuario, altura);
    System.out.format("A altura de %s é de: %.2fm.%n", nomeDoUsuario, altura);

    float peso = (float) 80.5;

    boolean podeDirigir = false;

    tiraCarteiraDeMotorista();

    podeDirigir = true;

    char letraInicialDoNome = 'J';

    letraInicialDoNome = 'V';

    // letraInicialDoNome = "João";

    final double PI = 3.1415;

    int largura = (int) 23.8;

    System.out.println(largura);
  }

  public static void tiraCarteiraDeMotorista() {}*/

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    System.out.println("Digite seu nome:");
    String nomeUsuario = entrada.nextLine();

    System.out.println("O nome digitado foi: " + nomeUsuario);

    System.out.println("Digite sua altura:");
    double altura = Double.parseDouble(entrada.nextLine());

    System.out.println("Digite sua data de nascimento: dd/mm/AAAA");
    String dataNascimento = entrada.nextLine();

    // String dataNascimento = Integer.toString(25021991);

    System.out.printf("O usuário %s tem uma altura de %.2fm.%n", nomeUsuario, altura);
    System.out.println("Data nascimento: " + dataNascimento);

    System.out.println("Tamanho do nome: " + nomeUsuario.length());
    System.out.println("Nome em maiusculas: " + nomeUsuario.toUpperCase());
    System.out.println("Nome em minusculas: " + nomeUsuario.toLowerCase());
    System.out.println("     Teste de trim      ".trim());

    String teste = new String("Teste");

    String teste2 = "Teste";

    System.out.println(teste == teste2);
    System.out.println(teste.equals(teste2));

    String minusculas = "palavra";
    String maiusculas = "PALAVRA";

    System.out.println(minusculas.equalsIgnoreCase(maiusculas));

    System.out.println("Primeira letra do nome: " + nomeUsuario.charAt(0));
    System.out.println("Última letra do nome: " + nomeUsuario.charAt(nomeUsuario.length() - 1));
    System.out.println(nomeUsuario.indexOf('b'));
    System.out.println(nomeUsuario.lastIndexOf('o'));

    String nomeSemAcento = nomeUsuario.replace('ã', 'a');

    System.out.println(nomeSemAcento);

    System.out.println(nomeUsuario.substring(nomeUsuario.indexOf(' ') + 1));
    System.out.println(nomeUsuario.substring(0, nomeUsuario.indexOf(' ')));

    String testeVazio = "  . ";
    System.out.println(testeVazio.isBlank());
    System.out.println(testeVazio.isEmpty());
  }
}

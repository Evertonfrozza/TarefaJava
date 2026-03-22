package newpack;

import java.util.Scanner;

public class TarefaJava {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		System.out.print("Informe uma senha: ");
		String senha = teclado.nextLine();

		if (senhaValida(senha)) {
			System.out.println("Senha válida.");
		} else {
			System.out.println("Senha inválida.");
		}

		teclado.close();
	}

	public static boolean senhaValida(String senha) {

		if (senha.length() < 8) {
			return false;
		}

		boolean temMaiuscula = false;
		boolean temMinuscula = false;
		boolean temNumero = false;

		for (int i = 0; i < senha.length(); i++) {
			char c = senha.charAt(i);

			if (Character.isUpperCase(c)) {
				temMaiuscula = true;
			} else if (Character.isLowerCase(c)) {
				temMinuscula = true;
			} else if (Character.isDigit(c)) {
				temNumero = true;
			}
		}
		return temMaiuscula && temMinuscula && temNumero;

	}

}

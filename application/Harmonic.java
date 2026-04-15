package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.entities.CampoHarmonico;

public class Harmonic {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Digite uma nota: ");
		String nota = sc.nextLine().toUpperCase();
		
		CampoHarmonico campoHarmonico = new CampoHarmonico();
		List<String> campo = new ArrayList<>();
		
		campoHarmonico.preencherCampo(nota, campo);
	
		campo.forEach(System.out::println);

		sc.close();
	}
}
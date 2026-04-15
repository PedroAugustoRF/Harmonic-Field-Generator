package model.entities;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CampoHarmonico {
	private List<String> listaNotas = Arrays.asList("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B",
			"C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B", "C");
	private Map<String, Integer> notas = new LinkedHashMap<>();

	public CampoHarmonico() {
		notas.put("C", 0);
		notas.put("C#", 1);
		notas.put("D", 2);
		notas.put("D#", 3);
		notas.put("E", 4);
		notas.put("F", 5);
		notas.put("F#", 6);
		notas.put("G", 7);
		notas.put("G#", 8);
		notas.put("A", 9);
		notas.put("A#", 10);
		notas.put("B", 11);
	}

	public List<String> preencherCampo(String nota, List<String> campo) {
		int n = notas.getOrDefault(nota, -1);
		int[] intervalos = {0, 2, 4, 5, 7, 9, 11};
		String[] tipos = { "", "m", "m", "", "", "m", "dim" };

		for (int i = 0; i < intervalos.length; i++)
			campo.add(listaNotas.get(n + intervalos[i]) + tipos[i]);

		return campo;
	}
}

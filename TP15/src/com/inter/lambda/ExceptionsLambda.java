package com.inter.lambda;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Function;

public class ExceptionsLambda {
	public static void main(String[] args) {
		Function<Path, String> lireFichier = path -> {
			try {
				return new String(Files.readAllBytes(path));
			} catch (IOException e) {
				return "Erreur : " + e.getMessage();
			}
		};

		String resultat = lireFichier.apply(Paths.get("fichier_inexistant.txt"));
		System.out.println(resultat);
	}
}
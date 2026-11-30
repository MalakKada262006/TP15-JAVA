package com.inter.lambda;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class ComptageTodo {
	public static void main(String[] args) {
		Path dossierSrc = Paths.get("src");
		if (!Files.exists(dossierSrc)) {
			System.out.println("Dossier 'src' introuvable depuis : " + Paths.get("").toAbsolutePath());
			return;
		}

		try (Stream<Path> fichiers = Files.list(dossierSrc)) {
			long totalTodo = fichiers.filter(p -> p.toString().endsWith(".java")).flatMapToLong(p -> {
				try (Stream<String> lignes = Files.lines(p)) {
					long count = lignes.filter(l -> l.contains("TODO")).count();
					return LongStream.of(count);
				} catch (IOException e) {
					return LongStream.of(0L);
				}
			}).sum();

			System.out.println("Total de TODO : " + totalTodo);
		} catch (IOException e) {
			System.err.println("Erreur : " + e.getMessage());
		}
	}
}

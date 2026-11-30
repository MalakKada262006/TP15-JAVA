package com.inter.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class ReferencesMethodes {
	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Ali", "Badr", "Chaimae");
		System.out.println("Noms : " + noms);

		Function<String, Integer> longueur = String::length;
		System.out.println("Longueur de 'Ali' : " + longueur.apply("Ali"));

		String exemple = "Bonjour";
		Supplier<String> upperExemple = exemple::toUpperCase;
		System.out.println("Uppercase de 'exemple' : " + upperExemple.get());

		Function<String, String> upper = String::toUpperCase;
		System.out.println("Uppercase : " + upper.apply("monde"));

		Function<String, StringBuilder> stringBuilder = StringBuilder::new;
		System.out.println("SB : " + stringBuilder.apply("Test"));
	}
}
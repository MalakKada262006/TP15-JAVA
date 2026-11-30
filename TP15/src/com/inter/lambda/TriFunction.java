package com.inter.lambda;

import java.util.function.Function;

@FunctionalInterface
interface TriFonctionInterface<A, B, C, R> {
	R apply(A a, B b, C c);

	default <V> TriFonctionInterface<A, B, C, V> andThen(Function<? super R, ? extends V> after) {
		return (a, b, c) -> after.apply(this.apply(a, b, c));
	}
}

public class TriFunction {
	public static void main(String[] args) {
		TriFonctionInterface<Integer, Integer, Integer, Integer> somme = (a, b, c) -> a + b + c;

		TriFonctionInterface<Integer, Integer, Integer, Integer> sommeDoublee = somme.andThen(n -> n * 2);

		System.out.println("Somme : " + somme.apply(1, 2, 3)); // 6
		System.out.println("Somme doublée : " + sommeDoublee.apply(1, 2, 3)); // 12
	}
}

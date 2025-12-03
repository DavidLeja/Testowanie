package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SlowaTest {

    private final String napis = "vJrwpWtwJgWrhcsFMMfFFhFp";

    @Test
    public void testZwrocPierwszaPolowe() {
        String wynik = Slowa.pierwszaPolowa(napis);
        assertEquals("vJrwpWtwJgWr", wynik);
    }

    @Test
    public void testZwrocDrugaPolowe() {
        String wynik = Slowa.drugaPolowa(napis);
        assertEquals("hcsFMMfFFhFp", wynik);
    }

    @Test
    public void testZnajdzWspolnyElementDlaPrzykladu() {
        char wynik = Slowa.znajdzWspolnyElement(napis);
        assertEquals('p', wynik);
    }

    @Test
    public void testZnajdzWspolnyElementDlaInnegoPrzypadku() {
        String s = "wMqzrPNnfmLLzVjsshzs";
        char wynik = Slowa.znajdzWspolnyElement(s);
        assertEquals('z', wynik);
    }

    @Test
    public void testObliczPriorytetDlaMalejLitery() {
        int priorytetA = Slowa.obliczPriorytet('a');
        assertEquals(1, priorytetA);
        int priorytetP = Slowa.obliczPriorytet('p');
        assertEquals(16, priorytetP);
    }

    @Test
    public void testObliczPriorytetDlaDuzejLitery() {
        int priorytetA = Slowa.obliczPriorytet('A');
        assertEquals(27, priorytetA);
        int priorytetL = Slowa.obliczPriorytet('L');
        assertEquals(38, priorytetL);
    }

    @Test
    public void testObliczSumePriorytetow() {
        List<String> wejscie = Arrays.asList(
                "vJrwpWtwJgWrhcsFMMfFFhFp",
                "jqHRNqRjqzjGDLGLrsFMfFZSrLrFZsSL",
                "PmmdzqPrVvPwwTWBwg"
        );

        int suma = Slowa.obliczSumePriorytetow(wejscie);
        assertEquals(96, suma);
    }
}
package org.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class SlowaTest {
    @Test
    public void zwrocPierwszaPolowe(){
        String s = "vJrwpWtwJgWrhcsFMMfFFhFp";
        String w = Slowa.pierwszaPolowa(s);
        Assertions.assertEquals("vJrwpWtwJgWr", s);
    }

    @Test
    public void zwrocDrugaPolowe(){
        String s = "vJrwpWtwJgWrhcsFMMfFFhFp";
        String w = Slowa.drugaPolowa(s);
        Assertions.assertEquals("hcsFMMfFFhFp", s);
    }
}

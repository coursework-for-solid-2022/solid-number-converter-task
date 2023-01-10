package org.example;

import org.example.conversion.Convertable;

public class Converter {
    private Convertable converter;

    public Converter(Convertable converter) {
        this.converter = converter;
    }

    public String convert(String number) {
        return converter.convert(number);
    }
}

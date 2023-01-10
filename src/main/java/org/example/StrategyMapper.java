package org.example;

import org.example.conversion.Convertable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class StrategyMapper {
    HashMap<ArrayList<String>, Convertable> strategies;

    public StrategyMapper() {
        this.strategies= new HashMap<>();
    }

    public void addStrategyMapper(String typeToBeConverted, String typeAfterConversion, Convertable strategy) {
        this.strategies.put(new ArrayList<>(Arrays.asList(typeToBeConverted, typeAfterConversion)), strategy);
    }

    public Convertable getStrategy(String startType, String endType) {
        Convertable choosenStrategy =  this.strategies.get(new ArrayList<>(Arrays.asList(startType, endType)));
        if (choosenStrategy != null ) {
            return choosenStrategy;
        }
        else {
            throw new UnsupportedOperationException("Conversion not supported!");
        }
    }
}

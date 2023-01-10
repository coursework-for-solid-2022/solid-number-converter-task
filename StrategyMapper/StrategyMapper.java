package StrategyMapper;

import Conversion.Convertable;

import java.util.*;

public class StrategyMapper {
    HashMap<ArrayList<String>, Convertable> strategies;

    public StrategyMapper() {
        this.strategies= new HashMap<>();
    }

    public void addStrategyMapper(String startType, String endType, Convertable strategy) {
        this.strategies.put(new ArrayList<>(Arrays.asList(startType, endType)), strategy);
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

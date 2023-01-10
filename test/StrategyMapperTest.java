package test;

import Conversion.Convertable;
import Conversion.DecimalToBinary;
import StrategyMapper.StrategyMapper;
import org.hamcrest.core.IsInstanceOf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class StrategyMapperTest {
    private StrategyMapper strategyMapper;

    @BeforeEach
    void setUp() {
        strategyMapper = new StrategyMapper();
    }

    @Test
    public void shouldPassWhenStrategyDoesExist() {
        strategyMapper.addStrategyMapper("decimal", "binary", new DecimalToBinary());
         Convertable strategy = strategyMapper.getStrategy("decimal", "binary");
         assertThat(strategy, new IsInstanceOf(DecimalToBinary.class));
    }

    @Test
    public void shouldFailWhenStrategyDoesNotExist() {
        Exception exception = assertThrows(Exception.class, () -> strategyMapper.getStrategy("decimal", "binary"));
        assertTrue(exception.getMessage().contains("Conversion not supported!"));

    }
}

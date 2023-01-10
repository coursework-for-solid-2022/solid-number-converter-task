import org.example.StrategyMapper;
import org.example.conversion.Convertable;
import org.example.conversion.DecimalToBinary;
import org.hamcrest.core.IsInstanceOf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.hamcrest.MatcherAssert.assertThat;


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
        assertThat(strategy, new IsInstanceOf(DecimalToBinary.class));
    }

    @Test
    public void shouldFailWhenStrategyDoesNotExist() {
        Exception exception = assertThrows(Exception.class, () -> strategyMapper.getStrategy("decimal", "binary"));
        assertTrue(exception.getMessage().contains("Conversion not supported!"));

    }
}

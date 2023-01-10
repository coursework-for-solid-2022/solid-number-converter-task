import java.util.Objects;

public class ConversionType {
    private final String conversionFrom;
    private final String conversionTo;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ConversionType that = (ConversionType) o;
        return conversionFrom.equals(that.conversionFrom) && conversionTo.equals(that.conversionTo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(conversionFrom, conversionTo);
    }

    public ConversionType(String conversionFrom, String conversionTo) {
        this.conversionFrom = conversionFrom;
        this.conversionTo = conversionTo;
    }

}

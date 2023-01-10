package parsers;

public class ArgsParser {

    public String[] parse(String[] args){
        // this looks super boring but in more complex example parser would actually do more parsing
        String value = args[0];
        String typeToBeConverted = args[1];
        String typeAfterConversion = args[2];

        return new String[]{value, typeToBeConverted, typeAfterConversion};
    }

}

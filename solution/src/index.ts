import { BinaryToDecimal } from "./convert/binary-to-decimal";
import { Converter } from "./convert/converter";
import { DecimalToBinary } from "./convert/decimal-to-binary";


const converter: Converter = new Converter(new DecimalToBinary());
console.log(converter.convert('8'));
converter.changeConverter(new BinaryToDecimal());
console.log(converter.convert('1000'));

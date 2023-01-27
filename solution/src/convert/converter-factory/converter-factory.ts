
import { BinaryToDecimal } from "../converters/binary-to-decimal";
import { Converting } from "../converters/converting.interface";
import { DecimalToBinary } from "../converters/decimal-to-binary";
import { ConverterType } from "./converter-type.enum";

export class ConverterFactory {

  static create(converterType: ConverterType): Converting {
    switch(converterType) {
      case ConverterType.BinaryToDecimal:
        return new BinaryToDecimal();
      case ConverterType.DecimalToBinary:
        return new DecimalToBinary();
    }

  }

}





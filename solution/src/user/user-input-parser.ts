import { ConverterType } from "../convert/converter-factory/converter-type.enum";
import { AvailableConvertions } from "./available-conversions.enum";

export class UserInputParser {

  static parse(input: string | undefined): string[] {
    if(!input) {
      throw new Error('Wrong input');
    }
    return input!.split(' ');
  }

  static parseParam(param: string): ConverterType {
    if (param === AvailableConvertions.Binary) {
      return ConverterType.BinaryToDecimal;
    }
    return ConverterType.DecimalToBinary;
  }
}


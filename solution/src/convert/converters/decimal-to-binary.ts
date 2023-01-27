import { Converting } from "./converting.interface";
import { NumberParser } from "../number-parser/number-parser";

export class DecimalToBinary implements Converting {
  
  convert(input: string): string {
    if(!DecimalNumberValidator.isValid(input)) {
      throw new Error('Wrong input');
    }
    const decimal: number = NumberParser.parseFromStringToNumber(input);
    const bins: number[] = this.convertNumber(decimal);
    return NumberParser.parseArrayToString(bins);
  }

  private convertNumber(decimal: number): number[] {
    let binaryNum = [];
     while (decimal > 0) {
        binaryNum.push(decimal % 2);
        decimal = Math.floor(decimal / 2);
    }
    return binaryNum;
  }

}

class DecimalNumberValidator {

  private static validChars = new Set(['0', '1', '2', '3', '4', '5', '6', '7', '8', '9']);

  static isValid(input: string): boolean {
    return input
      .split('')
      .map(digit => this.validChars.has(digit))
      .every(value => value);
  }
}
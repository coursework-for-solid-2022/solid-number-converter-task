import { NumberParser } from "../number-parser/number-parser";
import { Converting } from "./converting.interface";

export class BinaryToDecimal implements Converting {

  convert(input: string): string {
    if(!BinaryNumberValidator.isValid(input)) {
      throw new Error('Wrong input');
    }
    const convertedValue: number = this.convertNumber(input);
    return NumberParser.parseFromNumberToString(convertedValue);
  }

  private convertNumber(input: string): number {
    let result = 0;
    let currentIndex = 0;
    for (let i = input.length - 1; i >= 0; i--) {
      const bit = input.charAt(i);
      if(this.isBitPresent(bit)) {
        result += Math.pow(2, currentIndex);
      }
      currentIndex++;
    }
    return result;
  }

  private isBitPresent(bit: string): boolean {
    return bit === BinaryValues.ONE;
  }

}

class BinaryNumberValidator {

  static isValid(input: string): boolean {
    return this.hasBinaryNumberFormat(input);
  }

  private static hasBinaryNumberFormat(input: string): boolean {
    return input
      .split('')
      .map(letter => this.isAllowedInBinaryNumber(letter))
      .every(value => value)
  }

  private static isAllowedInBinaryNumber(letter: string): boolean {
    return letter === BinaryValues.ZERO || letter === BinaryValues.ONE;
  }
}

enum BinaryValues {
  ZERO = '0',
  ONE = '1',
}
export class NumberParser {
  
  static parseFromNumberToString(input: number): string {
    return input.toString();
  }

  static parseFromStringToNumber(input: string): number {
    const parsedValue = Number.parseInt(input);
    if (isNaN(parsedValue)) {
      throw new Error('Cannot parse value');
    }
    return parsedValue;
  }

  static parseArrayToString(bits: number[]): string {
    let result = '';
    for (let j = bits.length - 1; j >= 0; j--){
      result += bits[j]
    }
    return result;

  }

}
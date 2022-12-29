import { Convertable } from "./convertable.interface";

export class DecimalToBinary implements Convertable {
  
  convert(input: string): string {
    const decimal: number = this.parseInputToNumber(input);
    const bins: number[] = this.coreConvertion(decimal);
    return this.mapConvertedArrayToString(bins);
  }

  private mapConvertedArrayToString(bins: number[]): string {
    let result = '';
    for (let j = bins.length - 1; j >= 0; j--){
      result += bins[j]
    }
    return result;
  }

  private coreConvertion(decimal: number): number[] {
    let binaryNum = [];
     while (decimal > 0) {
        binaryNum.push(decimal % 2);
        decimal = Math.floor(decimal / 2);
    }
    return binaryNum;
  }

  private parseInputToNumber(input: string): number {
    const parsedValue = Number.parseInt(input);
    if (this.isNumberInvalid(parsedValue)) {
      throw new Error('Cannot parse value');
    }
    return parsedValue;
  }

  private isNumberInvalid(value: number): boolean {
    return isNaN(value);
  }
}
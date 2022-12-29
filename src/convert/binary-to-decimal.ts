import { Convertable } from "./convertable.interface";

export class BinaryToDecimal implements Convertable {
  convert(input: string): string {
    this.checkInput(input);
    return this.coreConvertion(input).toString();
  }

  private coreConvertion(input: string): number {
    let result = 0;
    let currentIndex = 0;
    for (let i = input.length - 1; i >= 0; i--) {
      if(input.charAt(i) === '1') {
        result += Math.pow(2, currentIndex);
      }
      currentIndex++;
    }
    return result;
  }

  private checkInput(input: string): void {
    if(!this.isInputValid(input)) {
      throw new Error('Cannot parse value');
    }
  }

  private isInputValid(input: string): boolean {
    for(let i = 0; i < input.length; i++) {
      if (this.isLetterInvalid(input.charAt(i))) {
        return false;
      }
    }
    return true;
  }

  private isLetterInvalid(letter: string): boolean {
    return letter !== '0' && letter !== '1';
  }
}
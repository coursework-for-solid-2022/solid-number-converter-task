import { AvailableConvertions } from "./available-conversions.enum";

export class UserInputValidator {
  private static readonly EXPECTED_INPUT_SIZE = 3;

  static isValid(input: string[]): boolean {
    return this.isInputLengthPropriate(input) && this.areParamsCorrect(input); 
  }

  private static isInputLengthPropriate(input: string[]): boolean {
    return input.length === this.EXPECTED_INPUT_SIZE;
  }

  private static areParamsCorrect(input: string[]): boolean {
    const from: string = input[1];
    const to: string = input[2];
    return !this.areParamsTheSame(from, to) && this.isParamCorrect(from) && this.isParamCorrect(to);
  }

  private static areParamsTheSame(first: string, second: string): boolean {
    return first === second;
  }

  private static isParamCorrect(param: string): boolean {
    return param === AvailableConvertions.Binary || param === AvailableConvertions.Decimal;
  }
}
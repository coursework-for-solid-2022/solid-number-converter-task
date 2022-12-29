import { Convertable } from "./convertable.interface";

export class Converter {

  constructor(private convertable: Convertable) {}

  changeConverter(convertable: Convertable) {
    this.convertable = convertable;
  }

  convert(input: string): string {
    return this.convertable.convert(input);
  }
}
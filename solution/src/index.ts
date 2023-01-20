
// import { DecimalToBinary } from "./convert/converters/decimal-to-binary";

import { ConverterFactory } from "./convert/converter-factory/converter-factory";
import { ConverterType } from "./convert/converter-factory/converter-type.enum";
import { Converting } from "./convert/converters/converting.interface";
import { MockedUserCommunicator } from "./user/mocked-user.communicator";
import { UserInputParser } from "./user/user-input-parser";
import { UserInputValidator } from "./user/user-input-validator";

class Main {
  static run(userInputs: number): void {
    const userCommunicator = new MockedUserCommunicator();
    for(let i = 0; i < userInputs; i++) {
      try {
        const inputLine: string | undefined = userCommunicator.takeInput();
        this.inputHandler(inputLine);
      }catch(err: unknown) {
        console.log((err as Error).message);
      } 
    }

  }

  private static inputHandler(inputLine: string | undefined): void {
    const parsedInput: string[] = UserInputParser.parse(inputLine);
    if (!UserInputValidator.isValid(parsedInput)) {
      throw new Error('Wrong input');
    }
    const result = this.action(parsedInput);
    console.log(result);
  }

  private static action(parsedInput: string[]): string {
    const decisionParam: string = parsedInput[1];
    const value: string = parsedInput[0];

    const decision: ConverterType = UserInputParser.parseParam(decisionParam);
    const converter: Converting = ConverterFactory.create(decision);
    return converter.convert(value);
  }

}

Main.run(10);
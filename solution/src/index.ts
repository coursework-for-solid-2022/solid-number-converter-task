
// import { DecimalToBinary } from "./convert/converters/decimal-to-binary";

import { ConverterFactory } from "./convert/converter-factory/converter-factory";
import { ConverterType } from "./convert/converter-factory/converter-type.enum";
import { Converting } from "./convert/converters/converting.interface";
import { describe, expect, expectThrownError, it } from "./test-functionality/test-funtions";
import { MockedUserCommunicator } from "./user/mocked-user.communicator";
import { UserInputParser } from "./user/user-input-parser";
import { UserInputValidator } from "./user/user-input-validator";

class Main {
  static run(userInputs: number): void {
    const userCommunicator = new MockedUserCommunicator();
    for(let i = 0; i < userInputs; i++) {
      try {
        const inputLine: string | undefined = userCommunicator.takeInput();
        const result = this.inputHandler(inputLine);
        console.log(result);
      }catch(err: unknown) {
        console.log((err as Error).message);
      } 
    }

  }

  static inputHandler(inputLine: string | undefined): string {
    const parsedInput: string[] = UserInputParser.parse(inputLine);
    if (!UserInputValidator.isValid(parsedInput)) {
      throw new Error('Wrong input');
    }
    const result = this.action(parsedInput);
    return result;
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



console.log();
console.log('TESTS');
describe('Decimal to Binary', () => {

  const correctTestCases = [
    { text: 'should convert correctly decimal to binary',
      input: '8 decimal binary',
      output: '1000' 
    },
    { text: 'should convert correctly decimal to binary',
      input: '2 decimal binary',
      output: '10' 
    },
    { text: 'should convert correctly decimal to binary',
      input: '5 decimal binary',
      output: '101' 
    }
  ]

  const incorrectTestCases = [
    { 
      text: 'should not convert decimal to binary',
      input: 'some random words',
    },
    { 
      text: 'should not convert decimal to binary',
      input: '5 decimal 5 binary',
    }, 
    { 
      text: 'should not convert decimal to binary',
      input: '5 decimal binarys',
    }, 
  ]

  correctTestCases.forEach( (testCase) => {
    it(testCase.text, () => {
      expect(Main.inputHandler(testCase.input)).equal(testCase.output);
    })
  })

  incorrectTestCases.forEach( (testCase) => {
    it(testCase.text, () => {
      expectThrownError(() => Main.inputHandler(testCase.input));
    })
  })

})

describe('Binary to Decimal', () => {

  const correctTestCases = [
    { text: 'should convert correctly binary to decimal',
      input: '1000 binary decimal',
      output: '8' 
    },
    { text: 'should convert correctly binary to decimal',
      input: '11000 binary decimal',
      output: '24' 
    },
    { text: 'should convert correctly binary to decimal',
      input: '0 binary decimal',
      output: '0' 
    },
  ]

  const incorrectTestCases = [
    { 
      text: 'should not convert decimal to binary',
      input: '1234 binary decimal',
    },
    { 
      text: 'should not convert decimal to binary',
      input: 'binary decimal',
    }, 
    { 
      text: 'should not convert decimal to binary',
      input: '',
    }, 
  ]

  correctTestCases.forEach( (testCase) => {
    it(testCase.text, () => {
      expect(Main.inputHandler(testCase.input)).equal(testCase.output);
    })
  })

  incorrectTestCases.forEach( (testCase) => {
    it(testCase.text, () => {
      expectThrownError(() => Main.inputHandler(testCase.input));
    })
  })

})

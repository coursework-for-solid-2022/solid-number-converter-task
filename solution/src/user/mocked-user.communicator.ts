export class MockedUserCommunicator {

  private userInputProvider = MockedUserInputs.provideMockedInput();
  
  takeInput(): string {
    return this.userInputProvider.next().value
  }

}

class MockedUserInputs {

  private static readonly mockedUserInput: string[] = [
    '1500100900 decimal binary',
    '8 decimal binary',
    '8 binary decimal',
    '1500100900 binary decimal',
    '1000 binary decimal',
    '1000 decimal binary',
    '1000 eee ooo',
    '',
  ];

  static *provideMockedInput(): Generator<string, any, undefined> {
    for(const input of this.mockedUserInput) {
      yield input;
    }
  }
}
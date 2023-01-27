export function it(text: string, callback: () => void): void {
  process.stdout.write(`${text}  `);
  try {
    callback();
  } catch(err: unknown) {
    resultInfo(false);
    console.log('Unhandled error in the test');
  }
} 

export function expect(value: any): { equal: (valueToCompare: any) => void}  {

  function equal(valueToCompare: any): void {
    const result = value === valueToCompare;
    resultInfo(result);
  }
  return {
    equal
  };

}

export function expectThrownError(callback: () => void): void {
  let error = false;
  try {
    callback();
  } catch(err: unknown) {
    error = true;
  }
  resultInfo(error)
}

export function describe(text: string, callback: () => void): void {
  console.log(text);
  callback();
}

function resultInfo(result: boolean): void {
  if (result) {
    console.log('✅');
  } else {
    console.log('❌');
  }
}
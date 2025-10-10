function isAlphabeticPalindrome(code) {
  let letters = [];
  for (let char of code) {
    if (/[A-Za-z]/.test(char)) {
      letters.push(char.toLowerCase());
    }
  }
  let left = 0;
  let right = letters.length - 1;
  while (left < right) {
    if (letters[left] !== letters[right]) {
      return 0;
    }
    left++;
    right--;
  }
  return 1;
}

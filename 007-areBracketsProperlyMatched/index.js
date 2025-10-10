function areBracketsProperlyMatched(code_snippet) {
  let brackets = code_snippet.split("").filter((ch) => "[](){}".includes(ch));
  if (brackets.length === 0) return 1;

  const match = { ")": "(", "]": "[", "}": "{" };
  let stack = [];

  for (let ch of brackets) {
    if (ch === "(" || ch === "[" || ch === "{") {
      stack.push(ch);
    } else if (")]}".includes(ch)) {
      if (stack.length === 0) return 0;
      let top = stack.at(-1);
      if (top === match[ch]) {
        stack.pop();
      }
    } else {
      return 0;
    }
  }

  return stack.length === 0 ? 1 : 0;
}

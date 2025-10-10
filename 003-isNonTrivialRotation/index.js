function isNonTrivialRotation(s1, s2) {
  if (s1.length === s2.length) return 0;
  if (s1 === s2) return 0;
  let contat = s1 + s1;
  contat.includes(s2) ? 1 : 0;
}

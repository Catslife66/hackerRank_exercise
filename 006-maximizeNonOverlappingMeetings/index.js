function maximizeNonOverlappingMeetings(meetings) {
  if (meetings.length === 0) return 0;
  meetings.sort((a, b) => a[1] - b[1]);
  let count = 1;
  let lastEnd = meetings[0][1];

  for (let i = 1; i < meetings.length; i++) {
    const [start, end] = meetings[i];
    if (start >= lastEnd) {
      count++;
      lastEnd = end;
    }
  }

  return count;
}

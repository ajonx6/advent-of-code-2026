import java.util.*;

public class Puzzle02 {
	public static Map<Character, Integer> chars = new HashMap<>();
	public static boolean debug = false;

	public static void main(String[] args) {
		Util.init();
		String[] data = Util.load("puzzle02").getFirst().split("");
		chars.put('r', 0);
		chars.put('o', 1);
		chars.put('y', 2);
		chars.put('g', 3);
		chars.put('b', 4);
		chars.put('v', 5);
		List<Integer> steps = Arrays.stream(data).mapToInt(s -> chars.get(s.charAt(0))).boxed().toList();

		long part1 = getPathLength(steps);
		System.out.println("Distance = " + part1);
		long part2 = getLongestPathLength(steps);
		System.out.println("Distance = " + part2);

		Util.end();
	}

	public static long getPathLength(List<Integer> steps) {
		int current = 0;
		int distance = 0;

		for (int next : steps) {
			if (next <= current) {
				int diff = current - next;
				distance += 6 - diff;
			} else {
				int diff = next - current;
				distance += diff;
			}
			current = next;
		}

		return distance;
	}

	public static long getLongestPathLength(List<Integer> steps) {
		int current = 0;
		int distance = 0;

		Map<Integer, Integer> freq = new HashMap<>();
		for (int step : steps) {
			freq.put(step, freq.getOrDefault(step, 0) + 1);
		}

		if (debug) System.out.println("Starts at " + current);

		while (!freq.isEmpty()) {
			if (freq.containsKey(current)) {
				distance += 6;

				int newFreq = freq.get(current) - 1;
				if (newFreq == 0) freq.remove(current);
				else freq.put(current, newFreq);
			} else {
				int nextCurrent = current + 6;
				while (nextCurrent >= 0 && !freq.containsKey(nextCurrent % 6)) {
					nextCurrent--;
				}

				int newLoc = nextCurrent % 6;
				int diff = newLoc - current;
				while (diff < 0) diff += 6;

				current = newLoc;
				distance += diff;

				int newFreq = freq.get(current) - 1;
				if (newFreq == 0) freq.remove(current);
				else freq.put(current, newFreq);
			}

			if (debug) System.out.println("Moved to " + current + " (dist = " + distance + ")");
		}

		return distance;
	}
}
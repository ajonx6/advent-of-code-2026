import java.util.*;

public class Puzzle01 {
	public static Map<Character, Integer> chars = new HashMap<>();

	public static void main(String[] args) {
		Util.init();
		List<String> data = Util.load("puzzle01");
		List<Integer> ids = data.stream().map(Integer::parseInt).toList();

		long part1 = getMostCommon(ids);
		System.out.println("ID product = " + part1);
		long part2 = getLeastCommon(ids);
		System.out.println("ID product = " + part2);

		Util.end();
	}

	public static long getMostCommon(List<Integer> ids) {
		Map<Integer, Integer> freq = new HashMap<>();
		for (int id : ids) {
			freq.put(id, freq.getOrDefault(id, 0) + 1);
		}

		PriorityQueue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry<Integer, Integer>::getValue));
		for (Map.Entry<Integer, Integer> pair : freq.entrySet()) {
			heap.offer(pair);
			if (heap.size() > 3) heap.poll();
		}

		long product = 1L;
		while (!heap.isEmpty()) {
			product *= heap.poll().getKey();
		}

		return product;
	}

	public static long getLeastCommon(List<Integer> ids) {
		Map<Integer, Integer> freq = new HashMap<>();
		for (int id : ids) {
			freq.put(id, freq.getOrDefault(id, 0) + 1);
		}

		PriorityQueue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry<Integer, Integer>::getValue).reversed());
		for (Map.Entry<Integer, Integer> pair : freq.entrySet()) {
			heap.offer(pair);
			if (heap.size() > 3) heap.poll();
		}

		long product = 1L;
		while (!heap.isEmpty()) {
			product *= heap.poll().getKey();
		}

		return product;
	}
}
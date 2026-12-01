import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

public class Day1 {
  public static void main(String[] args) throws FileNotFoundException {
    File file = new File("./inputs/day1.txt");
    Scanner fileReader = new Scanner(file);

    Map<Integer, Integer> map = new HashMap<>();
    PriorityQueue<Pair> pq = new PriorityQueue<>((p1, p2) -> p2.count - p1.count);

    PriorityQueue<Pair> pq_2 = new PriorityQueue<>((p1, p2) -> p1.count - p2.count);

    while (fileReader.hasNextLine()) {
      String in = fileReader.nextLine();
      int num = Integer.parseInt(in);
      map.put(num, map.getOrDefault(num, 0) + 1);
    }
    fileReader.close();

    map.forEach((num, count) -> {
      pq.add(new Pair(num, count));
      if (pq.size() > 3) {
        pq.poll();
      }
      pq_2.add(new Pair(num, count));
      if (pq_2.size() > 3) {
        pq_2.poll();
      }
    });

    int res = 1;
    int res_2 = 1;
    for (int i = 0; i < 3; i++) {
      Pair entry = pq.poll();
      Pair entry_2 = pq_2.poll();
      res *= entry.num();
      res_2 *= entry_2.num();
    }

    System.out.println(res);
    System.out.println(res_2);
  }

  public record Pair(int num, int count) {
  };
}
